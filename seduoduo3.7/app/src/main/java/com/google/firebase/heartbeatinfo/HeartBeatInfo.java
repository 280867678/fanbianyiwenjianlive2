package com.google.firebase.heartbeatinfo;

import androidx.annotation.NonNull;

/* loaded from: classes2.dex */
public interface HeartBeatInfo {

    /* loaded from: classes2.dex */
    public enum HeartBeat {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);
        

        /* renamed from: f */
        public final int f27509f;

        HeartBeat(int i) {
            this.f27509f = i;
        }

        /* renamed from: c */
        public int m15607c() {
            return this.f27509f;
        }
    }

    @NonNull
    /* renamed from: a */
    HeartBeat mo15608a(@NonNull String str);
}
