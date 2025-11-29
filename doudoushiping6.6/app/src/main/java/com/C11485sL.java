package com;

import android.os.Parcel;
import android.util.SparseIntArray;

/* compiled from: ۢۖۢۖۢۖۢۖۢۢۢۢۢۢۖۖۢۖۖۢۢۖۢۖۖۖۖۢۢۖ */
/* renamed from: com.sL */
/* loaded from: classes6.dex */
public class C11485sL extends AbstractC11421rA {

    /* renamed from: b */
    public final Parcel f39298b;

    /* renamed from: c */
    public final int f39299c;

    /* renamed from: d */
    public final int f39300d;

    /* renamed from: e */
    public final String f39301e;

    /* renamed from: g */
    public int f39303g;

    /* renamed from: a */
    public final SparseIntArray f39297a = new SparseIntArray();

    /* renamed from: f */
    public int f39302f = -1;

    public C11485sL(Parcel parcel, int i, int i2, String str) {
        this.f39303g = 0;
        this.f39298b = parcel;
        this.f39299c = i;
        this.f39300d = i2;
        this.f39303g = i;
        this.f39301e = str;
    }

    @Override // com.AbstractC11421rA
    /* renamed from: a */
    public void mo33453a() {
        int i = this.f39302f;
        if (i >= 0) {
            int i2 = this.f39297a.get(i);
            int dataPosition = this.f39298b.dataPosition();
            this.f39298b.setDataPosition(i2);
            this.f39298b.writeInt(dataPosition - i2);
            this.f39298b.setDataPosition(dataPosition);
        }
    }

    @Override // com.AbstractC11421rA
    /* renamed from: a */
    public boolean mo33452a(int i) {
        int i2;
        while (true) {
            int i3 = this.f39303g;
            if (i3 >= this.f39300d) {
                i2 = -1;
                break;
            }
            this.f39298b.setDataPosition(i3);
            int readInt = this.f39298b.readInt();
            int readInt2 = this.f39298b.readInt();
            this.f39303g += readInt;
            if (readInt2 == i) {
                i2 = this.f39298b.dataPosition();
                break;
            }
        }
        if (i2 == -1) {
            return false;
        }
        this.f39298b.setDataPosition(i2);
        return true;
    }

    @Override // com.AbstractC11421rA
    /* renamed from: b */
    public void mo33451b(int i) {
        mo33453a();
        this.f39302f = i;
        this.f39297a.put(i, this.f39298b.dataPosition());
        this.f39298b.writeInt(0);
        this.f39298b.writeInt(i);
    }
}
