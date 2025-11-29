package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public class SimpleCursorAdapter extends ResourceCursorAdapter {

    /* renamed from: m */
    public int[] f3862m;

    /* renamed from: n */
    public int[] f3863n;

    /* renamed from: o */
    public int f3864o;

    /* renamed from: p */
    public CursorToStringConverter f3865p;

    /* renamed from: q */
    public ViewBinder f3866q;

    /* renamed from: r */
    public String[] f3867r;

    /* loaded from: classes.dex */
    public interface CursorToStringConverter {
        CharSequence convertToString(Cursor cursor);
    }

    /* loaded from: classes.dex */
    public interface ViewBinder {
        boolean setViewValue(View view, Cursor cursor, int i);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* renamed from: a */
    public void mo39154a(View view, Context context, Cursor cursor) {
        ViewBinder viewBinder = this.f3866q;
        int[] iArr = this.f3863n;
        int length = iArr.length;
        int[] iArr2 = this.f3862m;
        for (int i = 0; i < length; i++) {
            View findViewById = view.findViewById(iArr[i]);
            if (findViewById != null) {
                if (viewBinder != null ? viewBinder.setViewValue(findViewById, cursor, iArr2[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i]);
                    if (string == null) {
                        string = "";
                    }
                    if (findViewById instanceof TextView) {
                        m39152a((TextView) findViewById, string);
                    } else if (findViewById instanceof ImageView) {
                        m39153a((ImageView) findViewById, string);
                    } else {
                        throw new IllegalStateException(findViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                    }
                }
            }
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* renamed from: b */
    public Cursor mo39151b(Cursor cursor) {
        m39155a(cursor, this.f3867r);
        return super.mo39151b(cursor);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public CharSequence convertToString(Cursor cursor) {
        CursorToStringConverter cursorToStringConverter = this.f3865p;
        if (cursorToStringConverter != null) {
            return cursorToStringConverter.convertToString(cursor);
        }
        int i = this.f3864o;
        if (i > -1) {
            return cursor.getString(i);
        }
        return super.convertToString(cursor);
    }

    /* renamed from: a */
    public void m39153a(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    /* renamed from: a */
    public void m39152a(TextView textView, String str) {
        textView.setText(str);
    }

    /* renamed from: a */
    public final void m39155a(Cursor cursor, String[] strArr) {
        if (cursor != null) {
            int length = strArr.length;
            int[] iArr = this.f3862m;
            if (iArr == null || iArr.length != length) {
                this.f3862m = new int[length];
            }
            for (int i = 0; i < length; i++) {
                this.f3862m[i] = cursor.getColumnIndexOrThrow(strArr[i]);
            }
            return;
        }
        this.f3862m = null;
    }
}
