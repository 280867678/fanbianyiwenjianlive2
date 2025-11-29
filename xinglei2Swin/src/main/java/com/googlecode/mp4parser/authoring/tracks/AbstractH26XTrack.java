package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractH26XTrack extends AbstractTrack {
    static int BUFFER = 67107840;
    protected List<CompositionTimeToSample$Entry> ctts = new ArrayList();
    private DataSource dataSource;
    protected long[] decodingTimes;
    protected List<SampleDependencyTypeBox$Entry> sdtp = new ArrayList();
    protected List<Integer> stss = new ArrayList();
    TrackMetaData trackMetaData = new TrackMetaData();

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    public AbstractH26XTrack(DataSource dataSource) {
        super(dataSource.toString());
        this.dataSource = dataSource;
    }

    protected java.nio.ByteBuffer findNextNal(com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack$LookAhead r2) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
    L_0x0000:
        r0 = r2.nextThreeEquals001();	 Catch:{ EOFException -> 0x001c }
        if (r0 != 0) goto L_0x000a;	 Catch:{ EOFException -> 0x001c }
    L_0x0006:
        r2.discardByte();	 Catch:{ EOFException -> 0x001c }
        goto L_0x0000;	 Catch:{ EOFException -> 0x001c }
    L_0x000a:
        r2.discardNext3AndMarkStart();	 Catch:{ EOFException -> 0x001c }
    L_0x000d:
        r0 = r2.nextThreeEquals000or001orEof();	 Catch:{ EOFException -> 0x001c }
        if (r0 != 0) goto L_0x0017;	 Catch:{ EOFException -> 0x001c }
    L_0x0013:
        r2.discardByte();	 Catch:{ EOFException -> 0x001c }
        goto L_0x000d;	 Catch:{ EOFException -> 0x001c }
    L_0x0017:
        r2 = r2.getNal();	 Catch:{ EOFException -> 0x001c }
        return r2;
    L_0x001c:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack.findNextNal(com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack$LookAhead):java.nio.ByteBuffer");
    }

    protected Sample createSampleObject(List<? extends ByteBuffer> list) {
        byte[] bArr = new byte[(list.size() * 4)];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        for (ByteBuffer remaining : list) {
            wrap.putInt(remaining.remaining());
        }
        ByteBuffer[] byteBufferArr = new ByteBuffer[(list.size() * 2)];
        for (int i = 0; i < list.size(); i++) {
            int i2 = i * 2;
            byteBufferArr[i2] = ByteBuffer.wrap(bArr, i * 4, 4);
            byteBufferArr[i2 + 1] = (ByteBuffer) list.get(i);
        }
        return new SampleImpl(byteBufferArr);
    }

    public long[] getSampleDurations() {
        return this.decodingTimes;
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return this.ctts;
    }

    public long[] getSyncSamples() {
        long[] jArr = new long[this.stss.size()];
        for (int i = 0; i < this.stss.size(); i++) {
            jArr[i] = (long) ((Integer) this.stss.get(i)).intValue();
        }
        return jArr;
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        return this.sdtp;
    }

    static InputStream cleanBuffer(InputStream inputStream) {
        return new CleanInputStream(inputStream);
    }

    protected static byte[] toArray(ByteBuffer byteBuffer) {
        byteBuffer = byteBuffer.duplicate();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr, 0, bArr.length);
        return bArr;
    }

    public void close() throws IOException {
        this.dataSource.close();
    }
}
