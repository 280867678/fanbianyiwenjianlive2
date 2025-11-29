package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.AbstractConcatenatedTimeline;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ConcatenatingMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class ConcatenatingMediaSource extends CompositeMediaSource<MediaSourceHolder> {

    /* renamed from: j */
    public static final MediaItem f16542j = new MediaItem.Builder().m30444b(Uri.EMPTY).m30457a();

    /* renamed from: k */
    public final List<MediaSourceHolder> f16543k;

    /* renamed from: l */
    public final Set<HandlerAndRunnable> f16544l;
    @Nullable

    /* renamed from: m */
    public Handler f16545m;

    /* renamed from: n */
    public final List<MediaSourceHolder> f16546n;

    /* renamed from: o */
    public final IdentityHashMap<MediaPeriod, MediaSourceHolder> f16547o;

    /* renamed from: p */
    public final Map<Object, MediaSourceHolder> f16548p;

    /* renamed from: q */
    public final Set<MediaSourceHolder> f16549q;

    /* renamed from: r */
    public final boolean f16550r;

    /* renamed from: s */
    public final boolean f16551s;

    /* renamed from: t */
    public boolean f16552t;

    /* renamed from: u */
    public Set<HandlerAndRunnable> f16553u;

    /* renamed from: v */
    public ShuffleOrder f16554v;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {

        /* renamed from: f */
        public final int f16555f;

        /* renamed from: g */
        public final int f16556g;

        /* renamed from: h */
        public final int[] f16557h;

        /* renamed from: i */
        public final int[] f16558i;

        /* renamed from: j */
        public final Timeline[] f16559j;

        /* renamed from: k */
        public final Object[] f16560k;

        /* renamed from: l */
        public final HashMap<Object, Integer> f16561l = new HashMap<>();

        public ConcatenatedTimeline(Collection<MediaSourceHolder> collection, ShuffleOrder shuffleOrder, boolean z) {
            super(z, shuffleOrder);
            int size = collection.size();
            this.f16557h = new int[size];
            this.f16558i = new int[size];
            this.f16559j = new Timeline[size];
            this.f16560k = new Object[size];
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (MediaSourceHolder mediaSourceHolder : collection) {
                this.f16559j[i3] = mediaSourceHolder.f16564a.m28182i();
                this.f16558i[i3] = i;
                this.f16557h[i3] = i2;
                i += this.f16559j[i3].mo27793b();
                i2 += this.f16559j[i3].mo27798a();
                Object[] objArr = this.f16560k;
                objArr[i3] = mediaSourceHolder.f16565b;
                HashMap<Object, Integer> hashMap = this.f16561l;
                Object obj = objArr[i3];
                i3++;
                hashMap.put(obj, Integer.valueOf(i3));
            }
            this.f16555f = i;
            this.f16556g = i2;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27798a() {
            return this.f16556g;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: b */
        public int mo28203b(int i) {
            return Util.m25316a(this.f16557h, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: c */
        public int mo28201c(int i) {
            return Util.m25316a(this.f16558i, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: d */
        public Object mo28200d(int i) {
            return this.f16560k[i];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: e */
        public int mo28199e(int i) {
            return this.f16557h[i];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: f */
        public int mo28198f(int i) {
            return this.f16558i[i];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: g */
        public Timeline mo28197g(int i) {
            return this.f16559j[i];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: b */
        public int mo28202b(Object obj) {
            Integer num = this.f16561l.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo27793b() {
            return this.f16555f;
        }
    }

    /* loaded from: classes.dex */
    private static final class FakeMediaSource extends BaseMediaSource {
        public FakeMediaSource() {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        /* renamed from: a */
        public MediaItem mo12168a() {
            return ConcatenatingMediaSource.f16542j;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        /* renamed from: a */
        public void mo12166a(MediaPeriod mediaPeriod) {
        }

        @Override // com.google.android.exoplayer2.source.BaseMediaSource
        /* renamed from: a */
        public void mo12162a(@Nullable TransferListener transferListener) {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        /* renamed from: b */
        public void mo12161b() {
        }

        @Override // com.google.android.exoplayer2.source.BaseMediaSource
        /* renamed from: h */
        public void mo12158h() {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        /* renamed from: a */
        public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class HandlerAndRunnable {

        /* renamed from: a */
        public final Handler f16562a;

        /* renamed from: b */
        public final Runnable f16563b;

        /* renamed from: a */
        public void m28218a() {
            this.f16562a.post(this.f16563b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MediaSourceHolder {

        /* renamed from: a */
        public final MaskingMediaSource f16564a;

        /* renamed from: d */
        public int f16567d;

        /* renamed from: e */
        public int f16568e;

        /* renamed from: f */
        public boolean f16569f;

        /* renamed from: c */
        public final List<MediaSource.MediaPeriodId> f16566c = new ArrayList();

        /* renamed from: b */
        public final Object f16565b = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z) {
            this.f16564a = new MaskingMediaSource(mediaSource, z);
        }

        /* renamed from: a */
        public void m28217a(int i, int i2) {
            this.f16567d = i;
            this.f16568e = i2;
            this.f16569f = false;
            this.f16566c.clear();
        }
    }

    /* loaded from: classes.dex */
    private static final class MessageData<T> {

        /* renamed from: a */
        public final int f16570a;

        /* renamed from: b */
        public final T f16571b;
        @Nullable

        /* renamed from: c */
        public final HandlerAndRunnable f16572c;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: c */
    public boolean mo28169c() {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: d */
    public synchronized Timeline mo28167d() {
        ShuffleOrder shuffleOrder;
        if (this.f16554v.getLength() != this.f16543k.size()) {
            shuffleOrder = this.f16554v.mo27998b().mo27996b(0, this.f16543k.size());
        } else {
            shuffleOrder = this.f16554v;
        }
        return new ConcatenatedTimeline(this.f16543k, shuffleOrder, this.f16550r);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: e */
    public void mo28226e() {
        super.mo28226e();
        this.f16549q.clear();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: f */
    public void mo28224f() {
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public synchronized void mo12158h() {
        super.mo12158h();
        this.f16546n.clear();
        this.f16549q.clear();
        this.f16548p.clear();
        this.f16554v = this.f16554v.mo27998b();
        if (this.f16545m != null) {
            this.f16545m.removeCallbacksAndMessages(null);
            this.f16545m = null;
        }
        this.f16552t = false;
        this.f16553u.clear();
        m28229a(this.f16544l);
    }

    /* renamed from: j */
    public final void m28222j() {
        Iterator<MediaSourceHolder> it = this.f16549q.iterator();
        while (it.hasNext()) {
            MediaSourceHolder next = it.next();
            if (next.f16566c.isEmpty()) {
                m28258a((ConcatenatingMediaSource) next);
                it.remove();
            }
        }
    }

    /* renamed from: k */
    public final Handler m28221k() {
        Handler handler = this.f16545m;
        Assertions.m25717a(handler);
        return handler;
    }

    /* renamed from: l */
    public final void m28220l() {
        m28237a((HandlerAndRunnable) null);
    }

    /* renamed from: m */
    public final void m28219m() {
        this.f16552t = false;
        Set<HandlerAndRunnable> set = this.f16553u;
        this.f16553u = new HashSet();
        m28272a((Timeline) new ConcatenatedTimeline(this.f16546n, this.f16554v, this.f16550r));
        m28221k().obtainMessage(5, set).sendToTarget();
    }

    /* renamed from: b */
    public final void m28228b(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f16569f && mediaSourceHolder.f16566c.isEmpty()) {
            this.f16549q.remove(mediaSourceHolder);
            m28253c((ConcatenatingMediaSource) mediaSourceHolder);
        }
    }

    /* renamed from: e */
    public static Object m28225e(Object obj) {
        return AbstractConcatenatedTimeline.m30816d(obj);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return f16542j;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public synchronized void mo12162a(@Nullable TransferListener transferListener) {
        super.mo12162a(transferListener);
        this.f16545m = new Handler(new Handler.Callback() { // from class: c.b.a.a.j.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ConcatenatingMediaSource.this.m28238a(message);
            }
        });
        if (this.f16543k.isEmpty()) {
            m28219m();
        } else {
            this.f16554v = this.f16554v.mo27996b(0, this.f16543k.size());
            m28239a(0, this.f16543k);
            m28220l();
        }
    }

    /* renamed from: d */
    public static Object m28227d(Object obj) {
        return AbstractConcatenatedTimeline.m30817c(obj);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        Object e = m28225e(mediaPeriodId.f16640a);
        MediaSource.MediaPeriodId a = mediaPeriodId.mo28166a(m28227d(mediaPeriodId.f16640a));
        MediaSourceHolder mediaSourceHolder = this.f16548p.get(e);
        if (mediaSourceHolder == null) {
            mediaSourceHolder = new MediaSourceHolder(new FakeMediaSource(), this.f16551s);
            mediaSourceHolder.f16569f = true;
            m28256a((ConcatenatingMediaSource) mediaSourceHolder, (MediaSource) mediaSourceHolder.f16564a);
        }
        m28236a(mediaSourceHolder);
        mediaSourceHolder.f16566c.add(a);
        MaskingMediaPeriod a2 = mediaSourceHolder.f16564a.mo12165a(a, allocator, j);
        this.f16547o.put(a2, mediaSourceHolder);
        m28222j();
        return a2;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        MediaSourceHolder remove = this.f16547o.remove(mediaPeriod);
        Assertions.m25717a(remove);
        MediaSourceHolder mediaSourceHolder = remove;
        mediaSourceHolder.f16564a.mo12166a(mediaPeriod);
        mediaSourceHolder.f16566c.remove(((MaskingMediaPeriod) mediaPeriod).f16606a);
        if (!this.f16547o.isEmpty()) {
            m28222j();
        }
        m28228b(mediaSourceHolder);
    }

    /* renamed from: a */
    public void mo27934b(MediaSourceHolder mediaSourceHolder, MediaSource mediaSource, Timeline timeline) {
        m28234a(mediaSourceHolder, timeline);
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.MediaPeriodId mo27937a(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < mediaSourceHolder.f16566c.size(); i++) {
            if (mediaSourceHolder.f16566c.get(i).f16643d == mediaPeriodId.f16643d) {
                return mediaPeriodId.mo28166a(m28231a(mediaSourceHolder, mediaPeriodId.f16640a));
            }
        }
        return null;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo28230a(MediaSourceHolder mediaSourceHolder, int i) {
        return i + mediaSourceHolder.f16568e;
    }

    /* renamed from: a */
    public final boolean m28238a(Message message) {
        int i = message.what;
        if (i == 0) {
            Object obj = message.obj;
            Util.m25335a(obj);
            MessageData messageData = (MessageData) obj;
            this.f16554v = this.f16554v.mo27996b(messageData.f16570a, ((Collection) messageData.f16571b).size());
            m28239a(messageData.f16570a, (Collection) messageData.f16571b);
            m28237a(messageData.f16572c);
        } else if (i == 1) {
            Object obj2 = message.obj;
            Util.m25335a(obj2);
            MessageData messageData2 = (MessageData) obj2;
            int i2 = messageData2.f16570a;
            int intValue = ((Integer) messageData2.f16571b).intValue();
            if (i2 == 0 && intValue == this.f16554v.getLength()) {
                this.f16554v = this.f16554v.mo27998b();
            } else {
                this.f16554v = this.f16554v.mo27999a(i2, intValue);
            }
            for (int i3 = intValue - 1; i3 >= i2; i3--) {
                m28243a(i3);
            }
            m28237a(messageData2.f16572c);
        } else if (i == 2) {
            Object obj3 = message.obj;
            Util.m25335a(obj3);
            MessageData messageData3 = (MessageData) obj3;
            ShuffleOrder shuffleOrder = this.f16554v;
            int i4 = messageData3.f16570a;
            this.f16554v = shuffleOrder.mo27999a(i4, i4 + 1);
            this.f16554v = this.f16554v.mo27996b(((Integer) messageData3.f16571b).intValue(), 1);
            m28242a(messageData3.f16570a, ((Integer) messageData3.f16571b).intValue());
            m28237a(messageData3.f16572c);
        } else if (i == 3) {
            Object obj4 = message.obj;
            Util.m25335a(obj4);
            MessageData messageData4 = (MessageData) obj4;
            this.f16554v = (ShuffleOrder) messageData4.f16571b;
            m28237a(messageData4.f16572c);
        } else if (i == 4) {
            m28219m();
        } else if (i == 5) {
            Object obj5 = message.obj;
            Util.m25335a(obj5);
            m28229a((Set) obj5);
        } else {
            throw new IllegalStateException();
        }
        return true;
    }

    /* renamed from: a */
    public final void m28237a(@Nullable HandlerAndRunnable handlerAndRunnable) {
        if (!this.f16552t) {
            m28221k().obtainMessage(4).sendToTarget();
            this.f16552t = true;
        }
        if (handlerAndRunnable != null) {
            this.f16553u.add(handlerAndRunnable);
        }
    }

    /* renamed from: a */
    public final synchronized void m28229a(Set<HandlerAndRunnable> set) {
        for (HandlerAndRunnable handlerAndRunnable : set) {
            handlerAndRunnable.m28218a();
        }
        this.f16544l.removeAll(set);
    }

    /* renamed from: a */
    public final void m28239a(int i, Collection<MediaSourceHolder> collection) {
        for (MediaSourceHolder mediaSourceHolder : collection) {
            i++;
            m28240a(i, mediaSourceHolder);
        }
    }

    /* renamed from: a */
    public final void m28240a(int i, MediaSourceHolder mediaSourceHolder) {
        if (i > 0) {
            MediaSourceHolder mediaSourceHolder2 = this.f16546n.get(i - 1);
            mediaSourceHolder.m28217a(i, mediaSourceHolder2.f16568e + mediaSourceHolder2.f16564a.m28182i().mo27793b());
        } else {
            mediaSourceHolder.m28217a(i, 0);
        }
        m28241a(i, 1, mediaSourceHolder.f16564a.m28182i().mo27793b());
        this.f16546n.add(i, mediaSourceHolder);
        this.f16548p.put(mediaSourceHolder.f16565b, mediaSourceHolder);
        m28256a((ConcatenatingMediaSource) mediaSourceHolder, (MediaSource) mediaSourceHolder.f16564a);
        if (!m28268g() || !this.f16547o.isEmpty()) {
            m28258a((ConcatenatingMediaSource) mediaSourceHolder);
        } else {
            this.f16549q.add(mediaSourceHolder);
        }
    }

    /* renamed from: a */
    public final void m28234a(MediaSourceHolder mediaSourceHolder, Timeline timeline) {
        int b;
        if (mediaSourceHolder.f16567d + 1 < this.f16546n.size() && (b = timeline.mo27793b() - (this.f16546n.get(mediaSourceHolder.f16567d + 1).f16568e - mediaSourceHolder.f16568e)) != 0) {
            m28241a(mediaSourceHolder.f16567d + 1, 0, b);
        }
        m28220l();
    }

    /* renamed from: a */
    public final void m28243a(int i) {
        MediaSourceHolder remove = this.f16546n.remove(i);
        this.f16548p.remove(remove.f16565b);
        m28241a(i, -1, -remove.f16564a.m28182i().mo27793b());
        remove.f16569f = true;
        m28228b(remove);
    }

    /* renamed from: a */
    public final void m28242a(int i, int i2) {
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        int i3 = this.f16546n.get(min).f16568e;
        List<MediaSourceHolder> list = this.f16546n;
        list.add(i2, list.remove(i));
        while (min <= max) {
            MediaSourceHolder mediaSourceHolder = this.f16546n.get(min);
            mediaSourceHolder.f16567d = min;
            mediaSourceHolder.f16568e = i3;
            i3 += mediaSourceHolder.f16564a.m28182i().mo27793b();
            min++;
        }
    }

    /* renamed from: a */
    public final void m28241a(int i, int i2, int i3) {
        while (i < this.f16546n.size()) {
            MediaSourceHolder mediaSourceHolder = this.f16546n.get(i);
            mediaSourceHolder.f16567d += i2;
            mediaSourceHolder.f16568e += i3;
            i++;
        }
    }

    /* renamed from: a */
    public final void m28236a(MediaSourceHolder mediaSourceHolder) {
        this.f16549q.add(mediaSourceHolder);
        m28254b((ConcatenatingMediaSource) mediaSourceHolder);
    }

    /* renamed from: a */
    public static Object m28231a(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m30819a(mediaSourceHolder.f16565b, obj);
    }
}
