package com;

import android.os.Parcelable;
import arm.z2;

/* compiled from: ۖۖۢۢۖۢۖۢۖۢۖۢۖۖۢۢۢۢۖۢۢۢۢۢۢۢۖۖۖۖ */
/* renamed from: com.rA */
/* loaded from: classes6.dex */
public abstract class AbstractC11421rA {
    /* renamed from: a */
    public static Class m33641a(Class<? extends z2> cls) {
        return Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
    }

    /* renamed from: a */
    public int m33643a(int i, int i2) {
        return !mo33452a(i2) ? i : ((C11485sL) this).f39298b.readInt();
    }

    /* renamed from: a */
    public abstract void mo33453a();

    /* renamed from: a */
    public abstract boolean mo33452a(int i);

    /* renamed from: b */
    public abstract void mo33451b(int i);

    /* renamed from: b */
    public void m33640b(int i, int i2) {
        mo33451b(i2);
        ((C11485sL) this).f39298b.writeInt(i);
    }

    /* renamed from: a */
    public <T extends Parcelable> T m33642a(T t, int i) {
        return !mo33452a(i) ? t : (T) ((C11485sL) this).f39298b.readParcelable(C11485sL.class.getClassLoader());
    }
}
