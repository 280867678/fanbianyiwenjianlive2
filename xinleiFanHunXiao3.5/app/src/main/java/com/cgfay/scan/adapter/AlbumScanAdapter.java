package com.cgfay.scan.adapter;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.TextView;
import com.cgfay.scan.C1554R;
import com.cgfay.scan.model.AlbumItem;

/* loaded from: classes7.dex */
public class AlbumScanAdapter extends CursorAdapter {
    public AlbumScanAdapter(Context context, Cursor cursor, boolean z) {
        super(context, cursor, z);
    }

    public AlbumScanAdapter(Context context, Cursor cursor, int i) {
        super(context, cursor, i);
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(C1554R.C1560layout.item_album_view, viewGroup, false);
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        AlbumItem valueOf = AlbumItem.valueOf(cursor);
        ((TextView) view.findViewById(C1554R.C1558id.tv_album_name)).setText(valueOf.getDisplayName(context));
        ((TextView) view.findViewById(C1554R.C1558id.tv_album_media_count)).setText(String.valueOf(valueOf.getCount()));
    }
}
