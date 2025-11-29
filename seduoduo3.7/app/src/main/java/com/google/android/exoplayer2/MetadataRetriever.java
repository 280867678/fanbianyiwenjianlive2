package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes.dex */
public final class MetadataRetriever {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MetadataRetrieverInternal {

        /* renamed from: a */
        public final MediaSourceFactory f14152a;

        /* renamed from: b */
        public final HandlerThread f14153b;

        /* renamed from: c */
        public final HandlerWrapper f14154c;

        /* renamed from: d */
        public final SettableFuture<TrackGroupArray> f14155d;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public final class MediaSourceHandlerCallback implements Handler.Callback {

            /* renamed from: a */
            public final MediaSourceCaller f14156a;

            /* renamed from: b */
            public MediaSource f14157b;

            /* renamed from: c */
            public MediaPeriod f14158c;
            public final /* synthetic */ MetadataRetrieverInternal this$0;

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes.dex */
            public final class MediaSourceCaller implements MediaSource.MediaSourceCaller {

                /* renamed from: a */
                public final MediaPeriodCallback f14159a;

                /* renamed from: b */
                public final Allocator f14160b;

                /* renamed from: c */
                public boolean f14161c;
                public final /* synthetic */ MediaSourceHandlerCallback this$1;

                /* loaded from: classes.dex */
                private final class MediaPeriodCallback implements MediaPeriod.Callback {
                    public final /* synthetic */ MediaSourceCaller this$2;

                    /* renamed from: b */
                    public void mo27029a(MediaPeriod mediaPeriod) {
                        this.this$2.this$1.this$0.f14154c.mo25413a(2).mo25399a();
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
                    /* renamed from: a */
                    public void mo28136a(MediaPeriod mediaPeriod) {
                        this.this$2.this$1.this$0.f14155d.mo16733b((SettableFuture) mediaPeriod.mo27018f());
                        this.this$2.this$1.this$0.f14154c.mo25413a(3).mo25399a();
                    }
                }

                @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
                /* renamed from: a */
                public void mo28165a(MediaSource mediaSource, Timeline timeline) {
                    if (!this.f14161c) {
                        this.f14161c = true;
                        this.this$1.f14158c = mediaSource.mo12165a(new MediaSource.MediaPeriodId(timeline.mo27797a(0)), this.f14160b, 0L);
                        this.this$1.f14158c.mo27030a(this.f14159a, 0L);
                    }
                }
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    this.f14157b = this.this$0.f14152a.mo12155a((MediaItem) message.obj);
                    this.f14157b.mo28172a(this.f14156a, (TransferListener) null);
                    this.this$0.f14154c.mo25401c(1);
                    return true;
                } else if (i == 1) {
                    try {
                        if (this.f14158c == null) {
                            MediaSource mediaSource = this.f14157b;
                            Assertions.m25717a(mediaSource);
                            mediaSource.mo12161b();
                        } else {
                            this.f14158c.mo27019e();
                        }
                        this.this$0.f14154c.mo25412a(1, 100);
                    } catch (Exception e) {
                        this.this$0.f14155d.mo16734a((Throwable) e);
                        this.this$0.f14154c.mo25413a(3).mo25399a();
                    }
                    return true;
                } else if (i == 2) {
                    MediaPeriod mediaPeriod = this.f14158c;
                    Assertions.m25717a(mediaPeriod);
                    mediaPeriod.mo27023b(0L);
                    return true;
                } else if (i != 3) {
                    return false;
                } else {
                    if (this.f14158c != null) {
                        MediaSource mediaSource2 = this.f14157b;
                        Assertions.m25717a(mediaSource2);
                        mediaSource2.mo12166a(this.f14158c);
                    }
                    MediaSource mediaSource3 = this.f14157b;
                    Assertions.m25717a(mediaSource3);
                    mediaSource3.mo28173a(this.f14156a);
                    this.this$0.f14154c.mo25405a((Object) null);
                    this.this$0.f14153b.quit();
                    return true;
                }
            }
        }
    }
}
