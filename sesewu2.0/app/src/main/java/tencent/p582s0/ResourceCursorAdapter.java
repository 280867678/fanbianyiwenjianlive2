package tencent.p582s0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: tencent.s0.c */
/* loaded from: classes.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {

    /* renamed from: i */
    public int f20102i;

    /* renamed from: j */
    public int f20103j;

    /* renamed from: k */
    public LayoutInflater f20104k;

    @Deprecated
    public ResourceCursorAdapter(Context context, int i, Cursor cursor, boolean z) {
        super(context, null, z);
        this.f20103j = i;
        this.f20102i = i;
        this.f20104k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // tencent.p582s0.CursorAdapter
    /* renamed from: d */
    public View mo3666d(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f20104k.inflate(this.f20102i, viewGroup, false);
    }
}
