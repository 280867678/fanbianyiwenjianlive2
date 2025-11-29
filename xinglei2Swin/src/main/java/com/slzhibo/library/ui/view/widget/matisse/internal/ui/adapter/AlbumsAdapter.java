package com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;

public class AlbumsAdapter extends CursorAdapter {
    private final Drawable mPlaceholder;

    public AlbumsAdapter(Context context, Cursor cursor, boolean z) {
        super(context, cursor, z);
        context = context.getTheme().obtainStyledAttributes(new int[]{R.attr.fq_album_thumbnail_placeholder});
        this.mPlaceholder = context.getDrawable(0);
        context.recycle();
    }

    public AlbumsAdapter(Context context, Cursor cursor, int i) {
        super(context, cursor, i);
        context = context.getTheme().obtainStyledAttributes(new int[]{R.attr.fq_album_thumbnail_placeholder});
        this.mPlaceholder = context.getDrawable(0);
        context.recycle();
    }

    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(R.layout.fq_matisse_album_list_item, viewGroup, false);
    }

    public void bindView(View view, Context context, Cursor cursor) {
        cursor = Album.valueOf(cursor);
        ((TextView) view.findViewById(R.id.album_name)).setText(cursor.getDisplayName(context));
        ((TextView) view.findViewById(R.id.album_media_count)).setText(String.valueOf(cursor.getCount()));
        SelectionSpec.getInstance().imageEngine.loadThumbnail(context, context.getResources().getDimensionPixelSize(R.dimen.fq_matisse_media_grid_size), this.mPlaceholder, (ImageView) view.findViewById(R.id.album_cover), cursor.getCoverUri());
    }
}
