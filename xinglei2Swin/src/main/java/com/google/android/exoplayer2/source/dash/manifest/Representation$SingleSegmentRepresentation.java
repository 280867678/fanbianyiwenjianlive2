package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import java.util.List;

public class Representation$SingleSegmentRepresentation extends Representation {
    private final String cacheKey;
    public final long contentLength;
    private final RangedUri indexUri;
    private final SingleSegmentIndex segmentIndex;
    public final Uri uri;

    public static Representation$SingleSegmentRepresentation newInstance(String str, long j, Format format, String str2, long j2, long j3, long j4, long j5, List<Descriptor> list, String str3, long j6) {
        return new Representation$SingleSegmentRepresentation(str, j, format, str2, new SegmentBase$SingleSegmentBase(new RangedUri(null, j2, (j3 - j2) + 1), 1, 0, j4, (j5 - j4) + 1), list, str3, j6);
    }

    public Representation$SingleSegmentRepresentation(String str, long j, Format format, String str2, SegmentBase$SingleSegmentBase segmentBase$SingleSegmentBase, List<Descriptor> list, String str3, long j2) {
        String str4;
        String str5 = str;
        super(str, j, format, str2, segmentBase$SingleSegmentBase, list, null);
        this.uri = Uri.parse(str2);
        this.indexUri = segmentBase$SingleSegmentBase.getIndex();
        SingleSegmentIndex singleSegmentIndex = null;
        if (str3 != null) {
            str4 = str3;
        } else if (str5 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            String str6 = ".";
            stringBuilder.append(str6);
            stringBuilder.append(format.id);
            stringBuilder.append(str6);
            long j3 = j;
            stringBuilder.append(j);
            str4 = stringBuilder.toString();
        } else {
            str4 = null;
        }
        r9.cacheKey = str4;
        r9.contentLength = j2;
        if (r9.indexUri == null) {
            singleSegmentIndex = new SingleSegmentIndex(new RangedUri(null, 0, j2));
        }
        r9.segmentIndex = singleSegmentIndex;
    }

    public RangedUri getIndexUri() {
        return this.indexUri;
    }

    public DashSegmentIndex getIndex() {
        return this.segmentIndex;
    }

    public String getCacheKey() {
        return this.cacheKey;
    }
}
