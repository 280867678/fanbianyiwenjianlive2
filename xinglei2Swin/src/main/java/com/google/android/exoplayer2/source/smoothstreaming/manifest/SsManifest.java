package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SsManifest implements FilterableManifest<SsManifest, StreamKey> {
    public static final int UNSET_LOOKAHEAD = -1;
    public final long durationUs;
    public final long dvrWindowLengthUs;
    public final boolean isLive;
    public final int lookAheadCount;
    public final int majorVersion;
    public final int minorVersion;
    public final SsManifest$ProtectionElement protectionElement;
    public final SsManifest$StreamElement[] streamElements;

    public SsManifest(int i, int i2, long j, long j2, long j3, int i3, boolean z, SsManifest$ProtectionElement ssManifest$ProtectionElement, SsManifest$StreamElement[] ssManifest$StreamElementArr) {
        long j4 = C.TIME_UNSET;
        long scaleLargeTimestamp = j2 == 0 ? C.TIME_UNSET : Util.scaleLargeTimestamp(j2, 1000000, j);
        if (j3 != 0) {
            j4 = Util.scaleLargeTimestamp(j3, 1000000, j);
        }
        this(i, i2, scaleLargeTimestamp, j4, i3, z, ssManifest$ProtectionElement, ssManifest$StreamElementArr);
    }

    private SsManifest(int i, int i2, long j, long j2, int i3, boolean z, SsManifest$ProtectionElement ssManifest$ProtectionElement, SsManifest$StreamElement[] ssManifest$StreamElementArr) {
        this.majorVersion = i;
        this.minorVersion = i2;
        this.durationUs = j;
        this.dvrWindowLengthUs = j2;
        this.lookAheadCount = i3;
        this.isLive = z;
        this.protectionElement = ssManifest$ProtectionElement;
        this.streamElements = ssManifest$StreamElementArr;
    }

    public final SsManifest copy(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        list = new ArrayList();
        List arrayList2 = new ArrayList();
        SsManifest$StreamElement ssManifest$StreamElement = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i);
            SsManifest$StreamElement ssManifest$StreamElement2 = this.streamElements[streamKey.streamElementIndex];
            if (!(ssManifest$StreamElement2 == ssManifest$StreamElement || ssManifest$StreamElement == null)) {
                list.add(ssManifest$StreamElement.copy((Format[]) arrayList2.toArray(new Format[0])));
                arrayList2.clear();
            }
            arrayList2.add(ssManifest$StreamElement2.formats[streamKey.trackIndex]);
            i++;
            ssManifest$StreamElement = ssManifest$StreamElement2;
        }
        if (ssManifest$StreamElement != null) {
            list.add(ssManifest$StreamElement.copy((Format[]) arrayList2.toArray(new Format[0])));
        }
        return new SsManifest(this.majorVersion, this.minorVersion, this.durationUs, this.dvrWindowLengthUs, this.lookAheadCount, this.isLive, this.protectionElement, (SsManifest$StreamElement[]) list.toArray(new SsManifest$StreamElement[0]));
    }
}
