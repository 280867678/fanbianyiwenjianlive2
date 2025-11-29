package e.t.a.h.f.k.w.e.c.a;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import e.t.a.h.f.k.w.e.a.c;

/* compiled from: AlbumsAdapter.java */
/* loaded from: classes2.dex */
public class a extends CursorAdapter {

    /* renamed from: b  reason: collision with root package name */
    public final Drawable f13651b;

    public a(Context context, Cursor cursor, boolean z) {
        super(context, cursor, z);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.fq_album_thumbnail_placeholder});
        this.f13651b = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        Album a2 = Album.a(cursor);
        ((TextView) view.findViewById(R$id.album_name)).setText(a2.a(context));
        ((TextView) view.findViewById(R$id.album_media_count)).setText(String.valueOf(a2.o()));
        c.g().p.a(context, context.getResources().getDimensionPixelSize(R$dimen.fq_matisse_media_grid_size), this.f13651b, (ImageView) view.findViewById(R$id.album_cover), a2.p());
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(R$layout.fq_matisse_album_list_item, viewGroup, false);
    }
}
