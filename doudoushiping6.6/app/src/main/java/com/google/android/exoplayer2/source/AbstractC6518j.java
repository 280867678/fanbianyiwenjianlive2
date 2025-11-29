package com.google.android.exoplayer2.source;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.j */
/* loaded from: classes4.dex */
public abstract class AbstractC6518j implements AbstractC6568t {
    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onDownstreamFormatChanged(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadCanceled(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadCompleted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadError(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadStarted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onMediaPeriodCreated(int i, AbstractC6541s.C6542a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onMediaPeriodReleased(int i, AbstractC6541s.C6542a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onReadingStarted(int i, AbstractC6541s.C6542a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onUpstreamDiscarded(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
    }
}
