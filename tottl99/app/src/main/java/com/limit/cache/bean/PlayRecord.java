package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class PlayRecord {
    private final int is_login;

    public PlayRecord(int i) {
        this.is_login = i;
    }

    public static /* synthetic */ PlayRecord copy$default(PlayRecord playRecord, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = playRecord.is_login;
        }
        return playRecord.copy(i);
    }

    public final int component1() {
        return this.is_login;
    }

    public final PlayRecord copy(int i) {
        return new PlayRecord(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PlayRecord) && this.is_login == ((PlayRecord) obj).is_login;
    }

    public int hashCode() {
        return this.is_login;
    }

    public final int is_login() {
        return this.is_login;
    }

    public String toString() {
        return "PlayRecord(is_login=" + this.is_login + ')';
    }
}
