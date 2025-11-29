package p006b.p040h.p041a;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: b.h.a.c */
/* loaded from: classes.dex */
public abstract class AbstractC1152c extends AbstractC1147a {

    /* renamed from: i */
    private int f5809i;

    /* renamed from: j */
    private int f5810j;

    /* renamed from: k */
    private LayoutInflater f5811k;

    @Deprecated
    public AbstractC1152c(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f5810j = i;
        this.f5809i = i;
        this.f5811k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p006b.p040h.p041a.AbstractC1147a
    /* renamed from: g */
    public View mo6123g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5811k.inflate(this.f5810j, viewGroup, false);
    }

    @Override // p006b.p040h.p041a.AbstractC1147a
    /* renamed from: h */
    public View mo1631h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5811k.inflate(this.f5809i, viewGroup, false);
    }
}
