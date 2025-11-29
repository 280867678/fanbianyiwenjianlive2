package io.rx_cache2;

public final class Reply<T> {
    private final T data;
    private final boolean isEncrypted;
    private final Source source;

    public Reply(T t, Source source, boolean z) {
        this.data = t;
        this.source = source;
        this.isEncrypted = z;
    }

    public T getData() {
        return this.data;
    }

    public Source getSource() {
        return this.source;
    }

    public boolean isEncrypted() {
        return this.isEncrypted;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reply{data=");
        stringBuilder.append(this.data);
        stringBuilder.append(", source=");
        stringBuilder.append(this.source);
        stringBuilder.append(", isEncrypted=");
        stringBuilder.append(this.isEncrypted);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
