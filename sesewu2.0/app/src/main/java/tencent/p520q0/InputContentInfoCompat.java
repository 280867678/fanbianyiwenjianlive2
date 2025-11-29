package tencent.p520q0;

import android.view.inputmethod.InputContentInfo;

/* renamed from: tencent.q0.d */
/* loaded from: classes.dex */
public final class InputContentInfoCompat {

    /* renamed from: a */
    public final AbstractC4425b f17541a;

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: tencent.q0.d$a */
    /* loaded from: classes.dex */
    public static final class C4424a implements AbstractC4425b {

        /* renamed from: a */
        public final InputContentInfo f17542a;

        public C4424a(Object obj) {
            this.f17542a = (InputContentInfo) obj;
        }

        /* renamed from: a */
        public Object m4808a() {
            return this.f17542a;
        }

        /* renamed from: b */
        public void m4807b() {
            this.f17542a.requestPermission();
        }
    }

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: tencent.q0.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC4425b {
    }

    public InputContentInfoCompat(AbstractC4425b bVar) {
        this.f17541a = bVar;
    }
}
