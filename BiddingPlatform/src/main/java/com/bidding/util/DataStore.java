package com.bidding.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic in-memory data store using Generics.
 * Acts as the runtime cache for Users, Products, and Bids.
 *
 * @param <T> The type of object to store (User, Product, Bid)
 */
public class DataStore<T> {

    // Internal list to hold all objects of type T
    private List<T> items;

    public DataStore() {
        this.items = new ArrayList<>();
    }

    /**
     * Reloads data from file to detect external changes made by other clients.
     */
    public void reloadFromFile(java.util.function.Supplier<List<T>> fileLoader) {
        synchronized (items) {
            items.clear();
            items.addAll(fileLoader.get());
        }
    }

    /**
     * Add a new item to the store (thread-safe).
     */
    public synchronized void add(T item) {
        items.add(item);
    }

    /**
     * Remove an item from the store (thread-safe).
     */
    public synchronized void remove(T item) {
        items.remove(item);
    }

    /**
     * Get all items in the store (thread-safe).
     */
    public synchronized List<T> getAll() {
        return new ArrayList<>(items); // Return a copy to prevent external mutation
    }

    /**
     * Replace all items (used after reloading from file) - thread-safe.
     */
    public synchronized void setAll(List<T> newItems) {
        this.items = new ArrayList<>(newItems);
    }

    /**
     * Clear all items (thread-safe).
     */
    public synchronized void clear() {
        items.clear();
    }

    /**
     * Get count of items (thread-safe).
     */
    public synchronized int size() {
        return items.size();
    }

    /**
     * Check if store is empty (thread-safe).
     */
    public synchronized boolean isEmpty() {
        return items.isEmpty();
    }
}
