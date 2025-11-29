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
    protected int[] f1853a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b */
    protected int[] f1854b;

    /* renamed from: c */
    String[] f1855c;

    /* renamed from: d */
    private int f1856d = -1;

    /* renamed from: p */
    private AbstractC0299a f1857p;

    /* renamed from: q */
    private AbstractC0300b f1858q;

    /* compiled from: SimpleCursorAdapter.java */
    /* renamed from: androidx.c.a.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC0299a {
        /* renamed from: a */
        CharSequence m42147a(Cursor cursor);
    }

    /* compiled from: SimpleCursorAdapter.java */
    /* renamed from: androidx.c.a.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC0300b {
        /* renamed from: a */
        boolean m42146a(View view, Cursor cursor, int i);
    }

    @Deprecated
    public SimpleCursorAdapter(Context context, int i, Cursor cursor, String[] strArr, int[] iArr) {
        super(context, i, cursor);
        this.f1854b = iArr;
        this.f1855c = strArr;
        m42158a(cursor, strArr);
    }

    public SimpleCursorAdapter(Context context, int i, Cursor cursor, String[] strArr, int[] iArr, int i2) {
        super(context, i, cursor, i2);
        this.f1854b = iArr;
        this.f1855c = strArr;
        m42158a(cursor, strArr);
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public void mo42156a(View view, Context context, Cursor cursor) {
        AbstractC0300b bVar = this.f1858q;
        int[] iArr = this.f1854b;
        int length = iArr.length;
        int[] iArr2 = this.f1853a;
        for (int i = 0; i < length; i++) {
            View findViewById = view.findViewById(iArr[i]);
            if (findViewById != null) {
                if (bVar != null ? bVar.m42146a(findViewById, cursor, iArr2[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i]);
                    if (string == null) {
                        string = "";
                    }
                    if (findViewById instanceof TextView) {
                        m42154a((TextView) findViewById, string);
                    } else if (findViewById instanceof ImageView) {
                        m42155a((ImageView) findViewById, string);
                    } else {
                        throw new IllegalStateException(findViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public AbstractC0300b m42160a() {
        return this.f1858q;
    }

    /* renamed from: a */
    public void m42152a(AbstractC0300b bVar) {
        this.f1858q = bVar;
    }

    /* renamed from: a */
    public void m42155a(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    /* renamed from: a */
    public void m42154a(TextView textView, String str) {
        textView.setText(str);
    }

    /* renamed from: b */
    public int m42151b() {
        return this.f1856d;
    }

    /* renamed from: a */
    public void m42159a(int i) {
        this.f1856d = i;
    }

    /* renamed from: f */
    public AbstractC0299a m42148f() {
        return this.f1857p;
    }

    /* renamed from: a */
    public void m42153a(AbstractC0299a aVar) {
        this.f1857p = aVar;
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0298a
    /* renamed from: b */
    public CharSequence mo42150b(Cursor cursor) {
        AbstractC0299a aVar = this.f1857p;
        if (aVar != null) {
            return aVar.m42147a(cursor);
        }
        int i = this.f1856d;
        if (i > -1) {
            return cursor.getString(i);
        }
        return super.mo42150b(cursor);
    }

    /* renamed from: a */
    private void m42158a(Cursor cursor, String[] strArr) {
        if (cursor != null) {
            int length = strArr.length;
            int[] iArr = this.f1853a;
            if (iArr == null || iArr.length != length) {
                this.f1853a = new int[length];
            }
            for (int i = 0; i < length; i++) {
                this.f1853a[i] = cursor.getColumnIndexOrThrow(strArr[i]);
            }
            return;
        }
        this.f1853a = null;
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: c */
    public Cursor mo42149c(Cursor cursor) {
        m42158a(cursor, this.f1855c);
        return super.mo42149c(cursor);
    }

    /* renamed from: a */
    public void m42157a(Cursor cursor, String[] strArr, int[] iArr) {
        this.f1855c = strArr;
        this.f1854b = iArr;
        m42158a(cursor, this.f1855c);
        super.mo42167a(cursor);
    }
}
