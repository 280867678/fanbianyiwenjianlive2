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
    private int f1858a;

    /* renamed from: b */
    private int f1859b;

    /* renamed from: c */
    private LayoutInflater f1860c;

    @Deprecated
    public ResourceCursorAdapter(Context context, int i, Cursor cursor) {
        super(context, cursor);
        this.f1859b = i;
        this.f1858a = i;
        this.f1860c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Deprecated
    public ResourceCursorAdapter(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f1859b = i;
        this.f1858a = i;
        this.f1860c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public ResourceCursorAdapter(Context context, int i, Cursor cursor, int i2) {
        super(context, cursor, i2);
        this.f1859b = i;
        this.f1858a = i;
        this.f1860c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public View mo37242a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f1860c.inflate(this.f1858a, viewGroup, false);
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: b */
    public View mo37240b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f1860c.inflate(this.f1859b, viewGroup, false);
    }

    /* renamed from: b */
    public void m37241b(int i) {
        this.f1858a = i;
    }

    /* renamed from: c */
    public void m37239c(int i) {
        this.f1859b = i;
    }
}
