package e.t.a.h.f.k.w.e.c.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.support.v7.widget.ListPopupWindow;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.TextView;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import e.t.a.h.f.k.w.e.d.e;

/* compiled from: AlbumsSpinner.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public CursorAdapter f13652a;

    /* renamed from: b  reason: collision with root package name */
    public TextView f13653b;

    /* renamed from: c  reason: collision with root package name */
    public ListPopupWindow f13654c;

    /* renamed from: d  reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f13655d;

    /* compiled from: AlbumsSpinner.java */
    /* renamed from: e.t.a.h.f.k.w.e.c.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0155a implements AdapterView.OnItemClickListener {
        public C0155a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
            a.this.a(adapterView.getContext(), i2);
            if (a.this.f13655d != null) {
                a.this.f13655d.onItemSelected(adapterView, view, i2, j);
            }
        }
    }

    /* compiled from: AlbumsSpinner.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R$dimen.fq_matisse_album_item_height);
            a.this.f13654c.setHeight(a.this.f13652a.getCount() > 6 ? dimensionPixelSize * 6 : dimensionPixelSize * a.this.f13652a.getCount());
            a.this.f13654c.show();
        }
    }

    public a(@NonNull Context context) {
        this.f13654c = new ListPopupWindow(context, null, R$attr.fq_listPopupWindowStyle);
        this.f13654c.setModal(true);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f13654c.setContentWidth((int) (216.0f * f2));
        this.f13654c.setHorizontalOffset((int) (16.0f * f2));
        this.f13654c.setVerticalOffset((int) (f2 * (-48.0f)));
        this.f13654c.setOnItemClickListener(new C0155a());
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f13655d = onItemSelectedListener;
    }

    public void b(Context context, int i2) {
        this.f13654c.setSelection(i2);
        a(context, i2);
    }

    public final void a(Context context, int i2) {
        this.f13654c.dismiss();
        Cursor cursor = this.f13652a.getCursor();
        cursor.moveToPosition(i2);
        String a2 = Album.a(cursor).a(context);
        if (this.f13653b.getVisibility() == 0) {
            this.f13653b.setText(a2);
        } else if (e.a()) {
            this.f13653b.setAlpha(0.0f);
            this.f13653b.setVisibility(0);
            this.f13653b.setText(a2);
            this.f13653b.animate().alpha(1.0f).setDuration(context.getResources().getInteger(17694722)).start();
        } else {
            this.f13653b.setVisibility(0);
            this.f13653b.setText(a2);
        }
    }

    public void a(CursorAdapter cursorAdapter) {
        this.f13654c.setAdapter(cursorAdapter);
        this.f13652a = cursorAdapter;
    }

    public void a(TextView textView) {
        this.f13653b = textView;
        Drawable drawable = this.f13653b.getCompoundDrawables()[2];
        TypedArray obtainStyledAttributes = this.f13653b.getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_album_element_color});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        drawable.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        this.f13653b.setVisibility(8);
        this.f13653b.setOnClickListener(new b());
        TextView textView2 = this.f13653b;
        textView2.setOnTouchListener(this.f13654c.createDragToOpenListener(textView2));
    }

    public void a(View view) {
        this.f13654c.setAnchorView(view);
    }
}
