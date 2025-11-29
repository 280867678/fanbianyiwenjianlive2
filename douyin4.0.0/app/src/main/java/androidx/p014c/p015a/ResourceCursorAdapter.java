package androidx.p014c.p015a;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.c.a.c */
/* loaded from: classes.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {

    /* renamed from: a */
    private int f1850a;

    /* renamed from: b */
    private int f1851b;

    /* renamed from: c */
    private LayoutInflater f1852c;

    @Deprecated
    public ResourceCursorAdapter(Context context, int i, Cursor cursor) {
        super(context, cursor);
        this.f1851b = i;
        this.f1850a = i;
        this.f1852c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Deprecated
    public ResourceCursorAdapter(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f1851b = i;
        this.f1850a = i;
        this.f1852c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public ResourceCursorAdapter(Context context, int i, Cursor cursor, int i2) {
        super(context, cursor, i2);
        this.f1851b = i;
        this.f1850a = i;
        this.f1852c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public View mo42164a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f1852c.inflate(this.f1850a, viewGroup, false);
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: b */
    public View mo42162b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f1852c.inflate(this.f1851b, viewGroup, false);
    }

    /* renamed from: b */
    public void m42163b(int i) {
        this.f1850a = i;
    }

    /* renamed from: c */
    public void m42161c(int i) {
        this.f1851b = i;
    }
}
