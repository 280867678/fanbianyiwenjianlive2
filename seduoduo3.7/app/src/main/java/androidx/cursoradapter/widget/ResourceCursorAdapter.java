package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {

    /* renamed from: j */
    public int f3859j;

    /* renamed from: k */
    public int f3860k;

    /* renamed from: l */
    public LayoutInflater f3861l;

    @Deprecated
    public ResourceCursorAdapter(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.f3860k = i;
        this.f3859j = i;
        this.f3861l = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* renamed from: a */
    public View mo39157a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f3861l.inflate(this.f3860k, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* renamed from: b */
    public View mo39156b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f3861l.inflate(this.f3859j, viewGroup, false);
    }
}
