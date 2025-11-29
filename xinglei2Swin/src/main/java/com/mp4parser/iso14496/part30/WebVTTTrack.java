package com.mp4parser.iso14496.part30;

import com.coremedia.iso.Utf8;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.util.CastUtils;
import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class WebVTTTrack extends AbstractTrack {
    WebVTTSampleEntry sampleEntry = new WebVTTSampleEntry();
    List<Sample> samples = new ArrayList();
    String[] subs;

    public void close() throws IOException {
    }

    public String getHandler() {
        return null;
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return null;
    }

    public long[] getSampleDurations() {
        return new long[0];
    }

    public List<Sample> getSamples() {
        return null;
    }

    public TrackMetaData getTrackMetaData() {
        return null;
    }

    public WebVTTTrack(DataSource dataSource) throws IOException {
        super(dataSource.toString());
        this.sampleEntry.addBox(new WebVTTConfigurationBox());
        this.sampleEntry.addBox(new WebVTTSourceLabelBox());
        ByteBuffer map = dataSource.map(0, (long) CastUtils.l2i(dataSource.size()));
        dataSource = new byte[CastUtils.l2i(dataSource.size())];
        map.get(dataSource);
        this.subs = Utf8.convert(dataSource).split("\\r?\\n");
        dataSource = "";
        int i = 0;
        while (i < this.subs.length) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(dataSource);
            stringBuilder.append(this.subs[i]);
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            dataSource = stringBuilder.toString();
            int i2 = i + 1;
            if (this.subs[i2].isEmpty() && this.subs[i + 2].isEmpty()) {
                break;
            }
            i = i2;
        }
        while (true) {
            dataSource = this.subs;
            if (i >= dataSource.length) {
                return;
            }
            if (dataSource[i].isEmpty() != null) {
                i++;
            } else {
                return;
            }
        }
    }
}
