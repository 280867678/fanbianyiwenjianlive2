package io.agora.rtc;

import com.amap.api.maps.utils.SpatialRelationUtil;
import com.autonavi.amap.mapcore.tools.GlMapUtil;

@Deprecated
/* loaded from: classes2.dex */
public class PublisherParameters {
    public int width = SpatialRelationUtil.A_CIRCLE_DEGREE;
    public int height = GlMapUtil.DEVICE_DISPLAY_DPI_XXHIGH;
    public int framerate = 15;
    public int bitrate = 500;
    public int defaultLayout = 1;
    public int audiosamplerate = 32000;
    public int audiobitrate = 52000;
    public int audiochannels = 1;
    public boolean owner = false;
    public int lifecycle = 1;
    public String publishUrl = null;
    public String rawStreamUrl = null;
    public String extraInfo = null;
    public String injectStreamUrl = null;
    public int injectStreamWidth = 0;
    public int injectStreamHeight = 0;
}
