package com.google.android.exoplayer2.text.webvtt;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.seven.movie.common.utils.IOUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class WebvttSubtitle implements Subtitle {
    private final long[] cueTimesUs = new long[(this.numCues * 2)];
    private final List<WebvttCue> cues;
    private final int numCues;
    private final long[] sortedCueTimesUs;

    public WebvttSubtitle(List<WebvttCue> list) {
        this.cues = list;
        this.numCues = list.size();
        for (int i = 0; i < this.numCues; i++) {
            WebvttCue webvttCue = (WebvttCue) list.get(i);
            int i2 = i * 2;
            long[] jArr = this.cueTimesUs;
            jArr[i2] = webvttCue.startTime;
            jArr[i2 + 1] = webvttCue.endTime;
        }
        list = this.cueTimesUs;
        this.sortedCueTimesUs = Arrays.copyOf(list, list.length);
        Arrays.sort(this.sortedCueTimesUs);
    }

    public int getNextEventTimeIndex(long j) {
        j = Util.binarySearchCeil(this.sortedCueTimesUs, j, false, false);
        return j < this.sortedCueTimesUs.length ? j : -1;
    }

    public int getEventTimeCount() {
        return this.sortedCueTimesUs.length;
    }

    public long getEventTime(int i) {
        boolean z = true;
        Assertions.checkArgument(i >= 0);
        if (i >= this.sortedCueTimesUs.length) {
            z = false;
        }
        Assertions.checkArgument(z);
        return this.sortedCueTimesUs[i];
    }

    public List<Cue> getCues(long j) {
        CharSequence charSequence = null;
        Cue cue = null;
        List list = cue;
        for (int i = 0; i < this.numCues; i++) {
            long[] jArr = this.cueTimesUs;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                if (list == null) {
                    list = new ArrayList();
                }
                Cue cue2 = (WebvttCue) this.cues.get(i);
                if (!cue2.isNormalCue()) {
                    list.add(cue2);
                } else if (cue == null) {
                    cue = cue2;
                } else {
                    CharSequence charSequence2 = IOUtils.LINE_SEPARATOR_UNIX;
                    if (charSequence == null) {
                        charSequence = new SpannableStringBuilder();
                        charSequence.append(cue.text).append(charSequence2).append(cue2.text);
                    } else {
                        charSequence.append(charSequence2).append(cue2.text);
                    }
                }
            }
        }
        if (charSequence != null) {
            list.add(new WebvttCue(charSequence));
        } else if (cue != null) {
            list.add(cue);
        }
        if (list != null) {
            return list;
        }
        return Collections.emptyList();
    }
}
