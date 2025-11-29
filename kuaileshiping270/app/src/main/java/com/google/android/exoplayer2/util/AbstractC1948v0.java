package com.google.android.exoplayer2.util;

import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.google.android.exoplayer2.util.v0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1948v0<T> {
    public static final OooO00o OooO00o = new OooO00o(null);

    /* renamed from: com.google.android.exoplayer2.util.v0$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final <T> AbstractC1948v0<T> OooO00o(C2057y yVar) {
            C1907tw.OooO0o0(yVar, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
            return new OooO0O0(yVar);
        }

        public final <T> AbstractC1948v0<T> OooO0O0(String str) {
            C1907tw.OooO0o0(str, "loadingMessage");
            return new OooO0OO(str);
        }

        public final <T> AbstractC1948v0<T> OooO0OO(T t) {
            return new OooO0o(t);
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.v0$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1948v0 {
        public final C2057y OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(C2057y yVar) {
            super(null);
            C1907tw.OooO0o0(yVar, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
            this.OooO0O0 = yVar;
        }

        public final C2057y OooO00o() {
            return this.OooO0O0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof OooO0O0) && C1907tw.OooO00o(this.OooO0O0, ((OooO0O0) obj).OooO0O0);
            }
            return true;
        }

        public int hashCode() {
            C2057y yVar = this.OooO0O0;
            if (yVar != null) {
                return yVar.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Error(error=" + this.OooO0O0 + ")";
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.v0$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1948v0 {
        public final String OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(String str) {
            super(null);
            C1907tw.OooO0o0(str, "loadingMessage");
            this.OooO0O0 = str;
        }

        public final String OooO00o() {
            return this.OooO0O0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof OooO0OO) && C1907tw.OooO00o(this.OooO0O0, ((OooO0OO) obj).OooO0O0);
            }
            return true;
        }

        public int hashCode() {
            String str = this.OooO0O0;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Loading(loadingMessage=" + this.OooO0O0 + ")";
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.v0$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o<T> extends AbstractC1948v0<T> {
        public final T OooO0O0;

        public OooO0o(T t) {
            super(null);
            this.OooO0O0 = t;
        }

        public final T OooO00o() {
            return this.OooO0O0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof OooO0o) && C1907tw.OooO00o(this.OooO0O0, ((OooO0o) obj).OooO0O0);
            }
            return true;
        }

        public int hashCode() {
            T t = this.OooO0O0;
            if (t != null) {
                return t.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Success(data=" + this.OooO0O0 + ")";
        }
    }

    public AbstractC1948v0() {
    }

    public /* synthetic */ AbstractC1948v0(C1728ow owVar) {
        this();
    }
}
