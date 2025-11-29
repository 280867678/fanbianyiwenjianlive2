package android.support.p025v4.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v4.widget.m */
/* loaded from: classes.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {

    /* renamed from: j */
    private int f2610j;

    /* renamed from: k */
    private int f2611k;

    /* renamed from: l */
    private LayoutInflater f2612l;

    @Deprecated
    public ResourceCursorAdapter(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f2611k = i;
        this.f2610j = i;
        this.f2612l = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.support.p025v4.widget.CursorAdapter
    /* renamed from: a */
    public View mo22043a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f2612l.inflate(this.f2610j, viewGroup, false);
    }

    @Override // android.support.p025v4.widget.CursorAdapter
    /* renamed from: b */
    public View mo23469b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f2612l.inflate(this.f2611k, viewGroup, false);
    }
}
