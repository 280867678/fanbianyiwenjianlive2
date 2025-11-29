package p067e.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter;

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
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;

/* renamed from: e.t.a.h.f.k.w.e.c.a.a */
/* loaded from: classes2.dex */
public class AlbumsAdapter extends CursorAdapter {

    /* renamed from: b */
    public final Drawable f19732b;

    public AlbumsAdapter(Context context, Cursor cursor, boolean z) {
        super(context, cursor, z);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.fq_album_thumbnail_placeholder});
        this.f19732b = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        Album a = Album.m13804a(cursor);
        ((TextView) view.findViewById(R$id.album_name)).setText(a.m13805a(context));
        ((TextView) view.findViewById(R$id.album_media_count)).setText(String.valueOf(a.m13802o()));
        SelectionSpec.m2024g().f19721p.mo2035a(context, context.getResources().getDimensionPixelSize(R$dimen.fq_matisse_media_grid_size), this.f19732b, (ImageView) view.findViewById(R$id.album_cover), a.m13801p());
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(R$layout.fq_matisse_album_list_item, viewGroup, false);
    }
}
