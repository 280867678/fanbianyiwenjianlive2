package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.MimeTypes;

/* loaded from: classes.dex */
public final class TrackSelectionUtil {

    /* loaded from: classes.dex */
    public interface AdaptiveTrackSelectionFactory {
        /* renamed from: a */
        ExoTrackSelection mo26500a(ExoTrackSelection.Definition definition);
    }

    /* renamed from: a */
    public static ExoTrackSelection[] m26501a(ExoTrackSelection.Definition[] definitionArr, AdaptiveTrackSelectionFactory adaptiveTrackSelectionFactory) {
        ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
        boolean z = false;
        for (int i = 0; i < definitionArr.length; i++) {
            ExoTrackSelection.Definition definition = definitionArr[i];
            if (definition != null) {
                if (definition.f18547b.length <= 1 || z) {
                    exoTrackSelectionArr[i] = new FixedTrackSelection(definition.f18546a, definition.f18547b[0], definition.f18548c);
                } else {
                    exoTrackSelectionArr[i] = adaptiveTrackSelectionFactory.mo26500a(definition);
                    z = true;
                }
            }
        }
        return exoTrackSelectionArr;
    }

    /* renamed from: a */
    public static boolean m26502a(TrackSelectionArray trackSelectionArray, int i) {
        for (int i2 = 0; i2 < trackSelectionArray.f18562a; i2++) {
            TrackSelection a = trackSelectionArray.m26506a(i2);
            if (a != null) {
                for (int i3 = 0; i3 < a.length(); i3++) {
                    if (MimeTypes.m25571g(a.mo26512a(i3).f13932l) == i) {
                        return true;
                    }
                }
                continue;
            }
        }
        return false;
    }
}
