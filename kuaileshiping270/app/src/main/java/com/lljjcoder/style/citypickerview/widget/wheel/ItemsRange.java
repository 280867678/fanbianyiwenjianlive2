package com.lljjcoder.style.citypickerview.widget.wheel;

/* loaded from: classes6.dex */
public class ItemsRange {
    public int count;
    public int first;

    public ItemsRange() {
        this(0, 0);
    }

    public boolean contains(int i) {
        return i >= getFirst() && i <= getLast();
    }

    public int getCount() {
        return this.count;
    }

    public int getFirst() {
        return this.first;
    }

    public int getLast() {
        return (getFirst() + getCount()) - 1;
    }

    public ItemsRange(int i, int i2) {
        this.first = i;
        this.count = i2;
    }
}
