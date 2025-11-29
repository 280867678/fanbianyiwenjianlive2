package com.slzhibo.library.p115ui.view.widget.matisse.internal.p120ui.adapter;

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
import com.slzhibo.library.C6128R;
import com.slzhibo.library.p115ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.p115ui.view.widget.matisse.internal.entity.SelectionSpec;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumsAdapter */
/* loaded from: classes11.dex */
public class AlbumsAdapter extends CursorAdapter {
    private final Drawable mPlaceholder;

    public AlbumsAdapter(Context context, Cursor cursor, boolean z) {
        super(context, cursor, z);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{C6128R.attr.fq_album_thumbnail_placeholder});
        this.mPlaceholder = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    public AlbumsAdapter(Context context, Cursor cursor, int i) {
        super(context, cursor, i);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{C6128R.attr.fq_album_thumbnail_placeholder});
        this.mPlaceholder = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(C6128R.C6135layout.fq_matisse_album_list_item, viewGroup, false);
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        Album valueOf = Album.valueOf(cursor);
        ((TextView) view.findViewById(C6128R.C6133id.album_name)).setText(valueOf.getDisplayName(context));
        ((TextView) view.findViewById(C6128R.C6133id.album_media_count)).setText(String.valueOf(valueOf.getCount()));
        SelectionSpec.getInstance().imageEngine.loadThumbnail(context, context.getResources().getDimensionPixelSize(C6128R.dimen.fq_matisse_media_grid_size), this.mPlaceholder, (ImageView) view.findViewById(C6128R.C6133id.album_cover), valueOf.getCoverUri());
    }
}
