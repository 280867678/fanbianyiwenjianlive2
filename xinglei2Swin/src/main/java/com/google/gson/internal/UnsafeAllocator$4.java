package com.google.gson.internal;

class UnsafeAllocator$4 extends UnsafeAllocator {
    UnsafeAllocator$4() {
    }

    public <T> T newInstance(Class<T> cls) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot allocate ");
        stringBuilder.append(cls);
        throw new UnsupportedOperationException(stringBuilder.toString());
    }
}
