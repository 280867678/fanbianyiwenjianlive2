package p006b.p040h.p041a;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: b.h.a.c */
/* loaded from: classes.dex */
public abstract class AbstractC1170c extends AbstractC1165a {

    /* renamed from: i */
    private int f5815i;

    /* renamed from: j */
    private int f5816j;

    /* renamed from: k */
    private LayoutInflater f5817k;

    @Deprecated
    public AbstractC1170c(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f5816j = i;
        this.f5815i = i;
        this.f5817k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p006b.p040h.p041a.AbstractC1165a
    /* renamed from: g */
    public View mo21452g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5817k.inflate(this.f5816j, viewGroup, false);
    }

    @Override // p006b.p040h.p041a.AbstractC1165a
    /* renamed from: h */
    public View mo21451h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5817k.inflate(this.f5815i, viewGroup, false);
    }
}
