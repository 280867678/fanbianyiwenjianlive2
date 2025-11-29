package com.zhihu.matisse.internal.p456ui.adapter;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.C17402c;
import java.io.File;

/* renamed from: com.zhihu.matisse.internal.ui.adapter.a */
/* loaded from: classes5.dex */
public class C17418a extends CursorAdapter {

    /* renamed from: a */
    private final Drawable f55362a;

    public C17418a(Context context, Cursor cursor, boolean z) {
        super(context, cursor, z);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{C17369R.attr.c_album_thumbnail_placeholder});
        this.f55362a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    public C17418a(Context context, Cursor cursor, int i) {
        super(context, cursor, i);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{C17369R.attr.c_album_thumbnail_placeholder});
        this.f55362a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(C17369R.C17373layout.album_list_item, viewGroup, false);
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        Album a = Album.m18437a(cursor);
        ((TextView) view.findViewById(C17369R.C17372id.album_name)).setText(a.m18438a(context));
        ((TextView) view.findViewById(C17369R.C17372id.album_media_count)).setText(String.valueOf(a.m18435c()));
        C17402c.m18420a().f55268p.mo18532a(context, context.getResources().getDimensionPixelSize(C17369R.dimen.media_grid_size), this.f55362a, (ImageView) view.findViewById(C17369R.C17372id.album_cover), Uri.fromFile(new File(a.m18436b())));
    }
}
