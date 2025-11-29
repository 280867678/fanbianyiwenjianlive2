package androidx.p014c.p015a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.c.a.d */
/* loaded from: classes.dex */
public class SimpleCursorAdapter extends ResourceCursorAdapter {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a */
    protected int[] f1861a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b */
    protected int[] f1862b;

    /* renamed from: c */
    String[] f1863c;

    /* renamed from: d */
    private int f1864d = -1;

    /* renamed from: p */
    private AbstractC0294a f1865p;

    /* renamed from: q */
    private AbstractC0295b f1866q;

    /* compiled from: SimpleCursorAdapter.java */
    /* renamed from: androidx.c.a.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC0294a {
        /* renamed from: a */
        CharSequence m37225a(Cursor cursor);
    }

    /* compiled from: SimpleCursorAdapter.java */
    /* renamed from: androidx.c.a.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC0295b {
        /* renamed from: a */
        boolean m37224a(View view, Cursor cursor, int i);
    }

    @Deprecated
    public SimpleCursorAdapter(Context context, int i, Cursor cursor, String[] strArr, int[] iArr) {
        super(context, i, cursor);
        this.f1862b = iArr;
        this.f1863c = strArr;
        m37236a(cursor, strArr);
    }

    public SimpleCursorAdapter(Context context, int i, Cursor cursor, String[] strArr, int[] iArr, int i2) {
        super(context, i, cursor, i2);
        this.f1862b = iArr;
        this.f1863c = strArr;
        m37236a(cursor, strArr);
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public void mo37234a(View view, Context context, Cursor cursor) {
        AbstractC0295b bVar = this.f1866q;
        int[] iArr = this.f1862b;
        int length = iArr.length;
        int[] iArr2 = this.f1861a;
        for (int i = 0; i < length; i++) {
            View findViewById = view.findViewById(iArr[i]);
            if (findViewById != null) {
                if (bVar != null ? bVar.m37224a(findViewById, cursor, iArr2[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i]);
                    if (string == null) {
                        string = "";
                    }
                    if (findViewById instanceof TextView) {
                        m37232a((TextView) findViewById, string);
                    } else if (findViewById instanceof ImageView) {
                        m37233a((ImageView) findViewById, string);
                    } else {
                        throw new IllegalStateException(findViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public AbstractC0295b m37238a() {
        return this.f1866q;
    }

    /* renamed from: a */
    public void m37230a(AbstractC0295b bVar) {
        this.f1866q = bVar;
    }

    /* renamed from: a */
    public void m37233a(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    /* renamed from: a */
    public void m37232a(TextView textView, String str) {
        textView.setText(str);
    }

    /* renamed from: b */
    public int m37229b() {
        return this.f1864d;
    }

    /* renamed from: a */
    public void m37237a(int i) {
        this.f1864d = i;
    }

    /* renamed from: f */
    public AbstractC0294a m37226f() {
        return this.f1865p;
    }

    /* renamed from: a */
    public void m37231a(AbstractC0294a aVar) {
        this.f1865p = aVar;
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0293a
    /* renamed from: b */
    public CharSequence mo37228b(Cursor cursor) {
        AbstractC0294a aVar = this.f1865p;
        if (aVar != null) {
            return aVar.m37225a(cursor);
        }
        int i = this.f1864d;
        if (i > -1) {
            return cursor.getString(i);
        }
        return super.mo37228b(cursor);
    }

    /* renamed from: a */
    private void m37236a(Cursor cursor, String[] strArr) {
        if (cursor != null) {
            int length = strArr.length;
            int[] iArr = this.f1861a;
            if (iArr == null || iArr.length != length) {
                this.f1861a = new int[length];
            }
            for (int i = 0; i < length; i++) {
                this.f1861a[i] = cursor.getColumnIndexOrThrow(strArr[i]);
            }
            return;
        }
        this.f1861a = null;
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: c */
    public Cursor mo37227c(Cursor cursor) {
        m37236a(cursor, this.f1863c);
        return super.mo37227c(cursor);
    }

    /* renamed from: a */
    public void m37235a(Cursor cursor, String[] strArr, int[] iArr) {
        this.f1863c = strArr;
        this.f1862b = iArr;
        m37236a(cursor, this.f1863c);
        super.mo37245a(cursor);
    }
}
