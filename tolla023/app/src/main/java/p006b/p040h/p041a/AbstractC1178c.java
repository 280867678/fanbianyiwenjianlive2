package p006b.p040h.p041a;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: b.h.a.c */
/* loaded from: classes.dex */
public abstract class AbstractC1178c extends AbstractC1173a {

    /* renamed from: i */
    private int f5800i;

    /* renamed from: j */
    private int f5801j;

    /* renamed from: k */
    private LayoutInflater f5802k;

    @Deprecated
    public AbstractC1178c(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f5801j = i;
        this.f5800i = i;
        this.f5802k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p006b.p040h.p041a.AbstractC1173a
    /* renamed from: g */
    public View mo22497g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5802k.inflate(this.f5801j, viewGroup, false);
    }

    @Override // p006b.p040h.p041a.AbstractC1173a
    /* renamed from: h */
    public View mo22496h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5802k.inflate(this.f5800i, viewGroup, false);
    }
}
