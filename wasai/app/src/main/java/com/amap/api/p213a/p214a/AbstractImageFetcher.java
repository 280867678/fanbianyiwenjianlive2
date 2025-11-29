package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amap.api.maps.model.Tile;
import com.amap.api.maps.model.TileProvider;
import com.amap.api.p213a.p214a.TileOverlayDelegateImp;

/* renamed from: com.amap.api.a.a.eo */
/* loaded from: classes.dex */
public class AbstractImageFetcher extends AbstractImageResizer {

    /* renamed from: e */
    private TileProvider f9447e = null;

    public AbstractImageFetcher(Context context, int i, int i2) {
        super(context, i, i2);
        m15374a(context);
    }

    /* renamed from: a */
    private void m15374a(Context context) {
        m15372b(context);
    }

    /* renamed from: a */
    public void m15373a(TileProvider tileProvider) {
        this.f9447e = tileProvider;
    }

    /* renamed from: b */
    private void m15372b(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            activeNetworkInfo.isConnectedOrConnecting();
        }
    }

    /* renamed from: c */
    private Bitmap m15371c(TileOverlayDelegateImp.C2010a aVar) {
        try {
            Tile tile = this.f9447e.getTile(aVar.f9185a, aVar.f9186b, aVar.f9187c);
            if (tile == null || tile == TileProvider.NO_TILE) {
                return null;
            }
            return BitmapFactory.decodeByteArray(tile.data, 0, tile.data.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.amap.api.p213a.p214a.AbstractImageResizer, com.amap.api.p213a.p214a.AbstractImageWorker
    /* renamed from: a */
    protected Bitmap mo15360a(Object obj) {
        return m15371c((TileOverlayDelegateImp.C2010a) obj);
    }
}
