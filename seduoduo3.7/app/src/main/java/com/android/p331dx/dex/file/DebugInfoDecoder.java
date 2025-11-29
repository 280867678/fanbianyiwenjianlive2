package com.android.p331dx.dex.file;

/* renamed from: com.android.dx.dex.file.DebugInfoDecoder */
/* loaded from: classes.dex */
public class DebugInfoDecoder {

    /* renamed from: com.android.dx.dex.file.DebugInfoDecoder$LocalEntry */
    /* loaded from: classes.dex */
    private static class LocalEntry {

        /* renamed from: a */
        public int f10020a;

        /* renamed from: b */
        public boolean f10021b;

        /* renamed from: c */
        public int f10022c;

        /* renamed from: d */
        public int f10023d;

        /* renamed from: e */
        public int f10024e;

        /* renamed from: f */
        public int f10025f;

        public String toString() {
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(this.f10020a);
            objArr[1] = this.f10021b ? "start" : "end";
            objArr[2] = Integer.valueOf(this.f10022c);
            objArr[3] = Integer.valueOf(this.f10023d);
            objArr[4] = Integer.valueOf(this.f10024e);
            objArr[5] = Integer.valueOf(this.f10025f);
            return String.format("[%x %s v%d %04x %04x %04x]", objArr);
        }
    }

    /* renamed from: com.android.dx.dex.file.DebugInfoDecoder$PositionEntry */
    /* loaded from: classes.dex */
    private static class PositionEntry {
    }
}
