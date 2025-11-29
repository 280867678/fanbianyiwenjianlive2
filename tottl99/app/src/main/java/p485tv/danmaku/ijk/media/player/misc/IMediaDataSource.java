package p485tv.danmaku.ijk.media.player.misc;

/* renamed from: tv.danmaku.ijk.media.player.misc.IMediaDataSource */
/* loaded from: classes2.dex */
public interface IMediaDataSource {
    void close();

    long getSize();

    int readAt(long j, byte[] bArr, int i, int i2);
}
