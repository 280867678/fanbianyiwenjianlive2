package com.google.android.exoplayer2.source.dash;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput.CryptoData;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.ManifestExpiryEventInfo;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

public final class PlayerEmsgHandler$PlayerTrackEmsgHandler implements TrackOutput {
    private final MetadataInputBuffer buffer = new MetadataInputBuffer();
    private final FormatHolder formatHolder = new FormatHolder();
    private final SampleQueue sampleQueue;
    final /* synthetic */ PlayerEmsgHandler this$0;

    PlayerEmsgHandler$PlayerTrackEmsgHandler(PlayerEmsgHandler playerEmsgHandler, SampleQueue sampleQueue) {
        this.this$0 = playerEmsgHandler;
        this.sampleQueue = sampleQueue;
    }

    public void format(Format format) {
        this.sampleQueue.format(format);
    }

    public int sampleData(ExtractorInput extractorInput, int i, boolean z) throws IOException, InterruptedException {
        return this.sampleQueue.sampleData(extractorInput, i, z);
    }

    public void sampleData(ParsableByteArray parsableByteArray, int i) {
        this.sampleQueue.sampleData(parsableByteArray, i);
    }

    public void sampleMetadata(long j, int i, int i2, int i3, CryptoData cryptoData) {
        this.sampleQueue.sampleMetadata(j, i, i2, i3, cryptoData);
        parseAndDiscardSamples();
    }

    public boolean maybeRefreshManifestBeforeLoadingNextChunk(long j) {
        return this.this$0.maybeRefreshManifestBeforeLoadingNextChunk(j);
    }

    public void onChunkLoadCompleted(Chunk chunk) {
        this.this$0.onChunkLoadCompleted(chunk);
    }

    public boolean maybeRefreshManifestOnLoadingError(Chunk chunk) {
        return this.this$0.maybeRefreshManifestOnLoadingError(chunk);
    }

    public void release() {
        this.sampleQueue.reset();
    }

    private void parseAndDiscardSamples() {
        while (this.sampleQueue.hasNextSample()) {
            DecoderInputBuffer dequeueSample = dequeueSample();
            if (dequeueSample != null) {
                long j = dequeueSample.timeUs;
                EventMessage eventMessage = (EventMessage) PlayerEmsgHandler.access$000(this.this$0).decode(dequeueSample).get(0);
                if (PlayerEmsgHandler.isPlayerEmsgEvent(eventMessage.schemeIdUri, eventMessage.value)) {
                    parsePlayerEmsgEvent(j, eventMessage);
                }
            }
        }
        this.sampleQueue.discardToRead();
    }

    @Nullable
    private MetadataInputBuffer dequeueSample() {
        this.buffer.clear();
        if (this.sampleQueue.read(this.formatHolder, this.buffer, false, false, 0) != -4) {
            return null;
        }
        this.buffer.flip();
        return this.buffer;
    }

    private void parsePlayerEmsgEvent(long j, EventMessage eventMessage) {
        long access$100 = PlayerEmsgHandler.access$100(eventMessage);
        if (access$100 != C.TIME_UNSET) {
            if (PlayerEmsgHandler.access$200(eventMessage) != null) {
                onMediaPresentationEndedMessageEncountered();
            } else {
                onManifestExpiredMessageEncountered(j, access$100);
            }
        }
    }

    private void onMediaPresentationEndedMessageEncountered() {
        PlayerEmsgHandler.access$300(this.this$0).sendMessage(PlayerEmsgHandler.access$300(this.this$0).obtainMessage(1));
    }

    private void onManifestExpiredMessageEncountered(long j, long j2) {
        PlayerEmsgHandler.access$300(this.this$0).sendMessage(PlayerEmsgHandler.access$300(this.this$0).obtainMessage(2, new ManifestExpiryEventInfo(j, j2)));
    }
}
