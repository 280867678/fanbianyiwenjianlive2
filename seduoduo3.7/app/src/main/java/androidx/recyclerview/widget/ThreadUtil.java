package androidx.recyclerview.widget;

import androidx.recyclerview.widget.TileList;

/* loaded from: classes.dex */
public interface ThreadUtil<T> {

    /* loaded from: classes.dex */
    public interface BackgroundCallback<T> {
        /* renamed from: a */
        void mo36997a(int i);

        /* renamed from: a */
        void mo36996a(int i, int i2);

        /* renamed from: a */
        void mo36995a(int i, int i2, int i3, int i4, int i5);

        /* renamed from: a */
        void mo36994a(TileList.Tile<T> tile);
    }

    /* loaded from: classes.dex */
    public interface MainThreadCallback<T> {
        /* renamed from: a */
        void mo36993a(int i, int i2);

        /* renamed from: a */
        void mo36992a(int i, TileList.Tile<T> tile);

        /* renamed from: b */
        void mo36991b(int i, int i2);
    }
}
