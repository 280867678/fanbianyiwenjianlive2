package b.d.b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RestrictTo;

/* compiled from: SimpleCursorAdapter.java */
/* loaded from: classes.dex */
public class d extends c {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected int[] C0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected int[] D0;
    private int E0 = -1;
    private a F0;
    private b G0;
    String[] H0;

    /* compiled from: SimpleCursorAdapter.java */
    /* loaded from: classes.dex */
    public interface a {
        CharSequence a(Cursor cursor);
    }

    /* compiled from: SimpleCursorAdapter.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(View view, Cursor cursor, int i);
    }

    @Deprecated
    public d(Context context, int i, Cursor cursor, String[] strArr, int[] iArr) {
        super(context, i, cursor);
        this.D0 = iArr;
        this.H0 = strArr;
        a(cursor, strArr);
    }

    @Override // b.d.b.a
    public void a(View view, Context context, Cursor cursor) {
        b bVar = this.G0;
        int[] iArr = this.D0;
        int length = iArr.length;
        int[] iArr2 = this.C0;
        for (int i = 0; i < length; i++) {
            View findViewById = view.findViewById(iArr[i]);
            if (findViewById != null) {
                if (bVar != null ? bVar.a(findViewById, cursor, iArr2[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i]);
                    if (string == null) {
                        string = "";
                    }
                    if (findViewById instanceof TextView) {
                        a((TextView) findViewById, string);
                    } else if (findViewById instanceof ImageView) {
                        a((ImageView) findViewById, string);
                    } else {
                        throw new IllegalStateException(findViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                    }
                }
            }
        }
    }

    public void c(int i) {
        this.E0 = i;
    }

    public a d() {
        return this.F0;
    }

    public int e() {
        return this.E0;
    }

    public b f() {
        return this.G0;
    }

    @Override // b.d.b.a
    public Cursor c(Cursor cursor) {
        a(cursor, this.H0);
        return super.c(cursor);
    }

    public d(Context context, int i, Cursor cursor, String[] strArr, int[] iArr, int i2) {
        super(context, i, cursor, i2);
        this.D0 = iArr;
        this.H0 = strArr;
        a(cursor, strArr);
    }

    public void a(b bVar) {
        this.G0 = bVar;
    }

    public void a(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    public void a(TextView textView, String str) {
        textView.setText(str);
    }

    public void a(a aVar) {
        this.F0 = aVar;
    }

    @Override // b.d.b.a, b.d.b.b.a
    public CharSequence a(Cursor cursor) {
        a aVar = this.F0;
        if (aVar != null) {
            return aVar.a(cursor);
        }
        int i = this.E0;
        if (i > -1) {
            return cursor.getString(i);
        }
        return super.a(cursor);
    }

    private void a(Cursor cursor, String[] strArr) {
        if (cursor != null) {
            int length = strArr.length;
            int[] iArr = this.C0;
            if (iArr == null || iArr.length != length) {
                this.C0 = new int[length];
            }
            for (int i = 0; i < length; i++) {
                this.C0[i] = cursor.getColumnIndexOrThrow(strArr[i]);
            }
            return;
        }
        this.C0 = null;
    }

    public void a(Cursor cursor, String[] strArr, int[] iArr) {
        this.H0 = strArr;
        this.D0 = iArr;
        a(cursor, this.H0);
        super.b(cursor);
    }
}
