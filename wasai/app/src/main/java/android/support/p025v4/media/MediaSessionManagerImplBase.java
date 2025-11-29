package android.support.p025v4.media;

import android.support.p025v4.media.MediaSessionManager;
import android.support.p025v4.p033f.ObjectsCompat;
import android.text.TextUtils;

/* renamed from: android.support.v4.media.m */
/* loaded from: classes.dex */
class MediaSessionManagerImplBase {

    /* renamed from: a */
    private static final boolean f2330a = MediaSessionManager.f2326a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaSessionManagerImplBase.java */
    /* renamed from: android.support.v4.media.m$a */
    /* loaded from: classes.dex */
    public static class C0431a implements MediaSessionManager.AbstractC0429b {

        /* renamed from: a */
        private String f2331a;

        /* renamed from: b */
        private int f2332b;

        /* renamed from: c */
        private int f2333c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0431a(String str, int i, int i2) {
            this.f2331a = str;
            this.f2332b = i;
            this.f2333c = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0431a)) {
                return false;
            }
            C0431a aVar = (C0431a) obj;
            return TextUtils.equals(this.f2331a, aVar.f2331a) && this.f2332b == aVar.f2332b && this.f2333c == aVar.f2333c;
        }

        public int hashCode() {
            return ObjectsCompat.m24268a(this.f2331a, Integer.valueOf(this.f2332b), Integer.valueOf(this.f2333c));
        }
    }
}
