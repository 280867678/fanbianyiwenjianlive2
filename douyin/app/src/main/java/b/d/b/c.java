package b.d.b;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: ResourceCursorAdapter.java */
/* loaded from: classes.dex */
public abstract class c extends a {
    private int A0;
    private LayoutInflater B0;
    private int z0;

    @Deprecated
    public c(Context context, int i, Cursor cursor) {
        super(context, cursor);
        this.A0 = i;
        this.z0 = i;
        this.B0 = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // b.d.b.a
    public View a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.B0.inflate(this.A0, viewGroup, false);
    }

    @Override // b.d.b.a
    public View b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.B0.inflate(this.z0, viewGroup, false);
    }

    public void a(int i) {
        this.A0 = i;
    }

    public void b(int i) {
        this.z0 = i;
    }

    @Deprecated
    public c(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.A0 = i;
        this.z0 = i;
        this.B0 = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public c(Context context, int i, Cursor cursor, int i2) {
        super(context, cursor, i2);
        this.A0 = i;
        this.z0 = i;
        this.B0 = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
