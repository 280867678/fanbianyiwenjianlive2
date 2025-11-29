package com.brentvatne.exoplayer;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.RNFetchBlob.RNFetchBlobConst;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import com.slzhibo.library.ui.view.widget.flexbox.FlexItem;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

public class ReactExoplayerViewManager extends ViewGroupManager<ReactExoplayerView> {
    private static final String PROP_BUFFER_CONFIG = "bufferConfig";
    private static final String PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = "bufferForPlaybackAfterRebufferMs";
    private static final String PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_MS = "bufferForPlaybackMs";
    private static final String PROP_BUFFER_CONFIG_MAX_BUFFER_MS = "maxBufferMs";
    private static final String PROP_BUFFER_CONFIG_MIN_BUFFER_MS = "minBufferMs";
    private static final String PROP_CONTROLS = "controls";
    private static final String PROP_DISABLE_FOCUS = "disableFocus";
    private static final String PROP_FULLSCREEN = "fullscreen";
    private static final String PROP_HIDE_SHUTTER_VIEW = "hideShutterView";
    private static final String PROP_MAXIMUM_BIT_RATE = "maxBitRate";
    private static final String PROP_MIN_LOAD_RETRY_COUNT = "minLoadRetryCount";
    private static final String PROP_MUTED = "muted";
    private static final String PROP_PAUSED = "paused";
    private static final String PROP_PLAY_IN_BACKGROUND = "playInBackground";
    private static final String PROP_PREVENTS_DISPLAY_SLEEP_DURING_VIDEO_PLAYBACK = "preventsDisplaySleepDuringVideoPlayback";
    private static final String PROP_PROGRESS_UPDATE_INTERVAL = "progressUpdateInterval";
    private static final String PROP_RATE = "rate";
    private static final String PROP_REPEAT = "repeat";
    private static final String PROP_REPORT_BANDWIDTH = "reportBandwidth";
    private static final String PROP_RESIZE_MODE = "resizeMode";
    private static final String PROP_SEEK = "seek";
    private static final String PROP_SELECTED_AUDIO_TRACK = "selectedAudioTrack";
    private static final String PROP_SELECTED_AUDIO_TRACK_TYPE = "type";
    private static final String PROP_SELECTED_AUDIO_TRACK_VALUE = "value";
    private static final String PROP_SELECTED_TEXT_TRACK = "selectedTextTrack";
    private static final String PROP_SELECTED_TEXT_TRACK_TYPE = "type";
    private static final String PROP_SELECTED_TEXT_TRACK_VALUE = "value";
    private static final String PROP_SELECTED_VIDEO_TRACK = "selectedVideoTrack";
    private static final String PROP_SELECTED_VIDEO_TRACK_TYPE = "type";
    private static final String PROP_SELECTED_VIDEO_TRACK_VALUE = "value";
    private static final String PROP_SRC = "src";
    private static final String PROP_SRC_HEADERS = "requestHeaders";
    private static final String PROP_SRC_ISCACHE = "isCache";
    private static final String PROP_SRC_TYPE = "type";
    private static final String PROP_SRC_URI = "uri";
    private static final String PROP_TEXT_TRACKS = "textTracks";
    private static final String PROP_USE_TEXTURE_VIEW = "useTextureView";
    private static final String PROP_VOLUME = "volume";
    private static final String REACT_CLASS = "RCTVideo";

    @Override // com.facebook.react.bridge.NativeModule, com.facebook.react.uimanager.ViewManager
    public String getName() {
        return REACT_CLASS;
    }

    /* access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ReactExoplayerView createViewInstance(ThemedReactContext themedReactContext) {
        return new ReactExoplayerView(themedReactContext);
    }

    public void onDropViewInstance(ReactExoplayerView reactExoplayerView) {
        reactExoplayerView.cleanUpResources();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        MapBuilder.Builder builder = MapBuilder.builder();
        String[] strArr = VideoEventEmitter.Events;
        for (String str : strArr) {
            builder.put(str, MapBuilder.of("registrationName", str));
        }
        return builder.build();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Map<String, Object> getExportedViewConstants() {
        return MapBuilder.of("ScaleNone", Integer.toString(0), "ScaleAspectFit", Integer.toString(0), "ScaleToFill", Integer.toString(3), "ScaleAspectFill", Integer.toString(4));
    }

    @ReactProp(name = PROP_SRC)
    public void setSrc(ReactExoplayerView reactExoplayerView, @Nullable ReadableMap readableMap) {
        Uri buildRawResourceUri;
        Context applicationContext = reactExoplayerView.getContext().getApplicationContext();
        Map<String, String> map = null;
        String string = readableMap.hasKey("uri") ? readableMap.getString("uri") : null;
        String string2 = readableMap.hasKey("type") ? readableMap.getString("type") : null;
        boolean z = readableMap.hasKey(PROP_SRC_ISCACHE) ? readableMap.getBoolean(PROP_SRC_ISCACHE) : false;
        if (readableMap.hasKey(PROP_SRC_HEADERS)) {
            map = toStringMap(readableMap.getMap(PROP_SRC_HEADERS));
        }
        if (!TextUtils.isEmpty(string)) {
            if (startsWithValidScheme(string)) {
                Uri parse = Uri.parse(string);
                if (parse != null) {
                    reactExoplayerView.setSrc(parse, string2, map, z);
                    return;
                }
                return;
            }
            int identifier = applicationContext.getResources().getIdentifier(string, "drawable", applicationContext.getPackageName());
            if (identifier == 0) {
                identifier = applicationContext.getResources().getIdentifier(string, "raw", applicationContext.getPackageName());
            }
            if (identifier > 0 && (buildRawResourceUri = RawResourceDataSource.buildRawResourceUri(identifier)) != null) {
                reactExoplayerView.setRawSrc(buildRawResourceUri, string2);
            }
        }
    }

    @ReactProp(name = "resizeMode")
    public void setResizeMode(ReactExoplayerView reactExoplayerView, String str) {
        reactExoplayerView.setResizeModeModifier(convertToIntDef(str));
    }

    @ReactProp(defaultBoolean = false, name = PROP_REPEAT)
    public void setRepeat(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setRepeatModifier(z);
    }

    @ReactProp(defaultBoolean = false, name = PROP_PREVENTS_DISPLAY_SLEEP_DURING_VIDEO_PLAYBACK)
    public void setPreventsDisplaySleepDuringVideoPlayback(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setPreventsDisplaySleepDuringVideoPlayback(z);
    }

    @ReactProp(name = PROP_SELECTED_VIDEO_TRACK)
    public void setSelectedVideoTrack(ReactExoplayerView reactExoplayerView, @Nullable ReadableMap readableMap) {
        Dynamic dynamic;
        String str = null;
        if (readableMap != null) {
            String string = readableMap.hasKey("type") ? readableMap.getString("type") : null;
            if (readableMap.hasKey(CommonProperties.VALUE)) {
                str = readableMap.getDynamic(CommonProperties.VALUE);
            }
            dynamic = str;
            str = string;
        } else {
            dynamic = null;
        }
        reactExoplayerView.setSelectedVideoTrack(str, dynamic);
    }

    @ReactProp(name = PROP_SELECTED_AUDIO_TRACK)
    public void setSelectedAudioTrack(ReactExoplayerView reactExoplayerView, @Nullable ReadableMap readableMap) {
        Dynamic dynamic;
        String str = null;
        if (readableMap != null) {
            String string = readableMap.hasKey("type") ? readableMap.getString("type") : null;
            if (readableMap.hasKey(CommonProperties.VALUE)) {
                str = readableMap.getDynamic(CommonProperties.VALUE);
            }
            dynamic = str;
            str = string;
        } else {
            dynamic = null;
        }
        reactExoplayerView.setSelectedAudioTrack(str, dynamic);
    }

    @ReactProp(name = PROP_SELECTED_TEXT_TRACK)
    public void setSelectedTextTrack(ReactExoplayerView reactExoplayerView, @Nullable ReadableMap readableMap) {
        Dynamic dynamic;
        String str = null;
        if (readableMap != null) {
            String string = readableMap.hasKey("type") ? readableMap.getString("type") : null;
            if (readableMap.hasKey(CommonProperties.VALUE)) {
                str = readableMap.getDynamic(CommonProperties.VALUE);
            }
            dynamic = str;
            str = string;
        } else {
            dynamic = null;
        }
        reactExoplayerView.setSelectedTextTrack(str, dynamic);
    }

    @ReactProp(name = PROP_TEXT_TRACKS)
    public void setPropTextTracks(ReactExoplayerView reactExoplayerView, @Nullable ReadableArray readableArray) {
        reactExoplayerView.setTextTracks(readableArray);
    }

    @ReactProp(defaultBoolean = false, name = PROP_PAUSED)
    public void setPaused(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setPausedModifier(z);
    }

    @ReactProp(defaultBoolean = false, name = PROP_MUTED)
    public void setMuted(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setMutedModifier(z);
    }

    @ReactProp(defaultFloat = FlexItem.FLEX_SHRINK_DEFAULT, name = PROP_VOLUME)
    public void setVolume(ReactExoplayerView reactExoplayerView, float f) {
        reactExoplayerView.setVolumeModifier(f);
    }

    @ReactProp(defaultFloat = 250.0f, name = PROP_PROGRESS_UPDATE_INTERVAL)
    public void setProgressUpdateInterval(ReactExoplayerView reactExoplayerView, float f) {
        reactExoplayerView.setProgressUpdateInterval(f);
    }

    @ReactProp(defaultBoolean = false, name = PROP_REPORT_BANDWIDTH)
    public void setReportBandwidth(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setReportBandwidth(z);
    }

    @ReactProp(name = PROP_SEEK)
    public void setSeek(ReactExoplayerView reactExoplayerView, float f) {
        reactExoplayerView.seekTo((long) Math.round(f * 1000.0f));
    }

    @ReactProp(name = PROP_RATE)
    public void setRate(ReactExoplayerView reactExoplayerView, float f) {
        reactExoplayerView.setRateModifier(f);
    }

    @ReactProp(name = PROP_MAXIMUM_BIT_RATE)
    public void setMaxBitRate(ReactExoplayerView reactExoplayerView, int i) {
        reactExoplayerView.setMaxBitRateModifier(i);
    }

    @ReactProp(name = PROP_MIN_LOAD_RETRY_COUNT)
    public void minLoadRetryCount(ReactExoplayerView reactExoplayerView, int i) {
        reactExoplayerView.setMinLoadRetryCountModifier(i);
    }

    @ReactProp(defaultBoolean = false, name = PROP_PLAY_IN_BACKGROUND)
    public void setPlayInBackground(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setPlayInBackground(z);
    }

    @ReactProp(defaultBoolean = false, name = PROP_DISABLE_FOCUS)
    public void setDisableFocus(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setDisableFocus(z);
    }

    @ReactProp(defaultBoolean = false, name = PROP_FULLSCREEN)
    public void setFullscreen(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setFullscreen(z);
    }

    @ReactProp(defaultBoolean = true, name = PROP_USE_TEXTURE_VIEW)
    public void setUseTextureView(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setUseTextureView(z);
    }

    @ReactProp(defaultBoolean = false, name = PROP_HIDE_SHUTTER_VIEW)
    public void setHideShutterView(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setHideShutterView(z);
    }

    @ReactProp(defaultBoolean = false, name = PROP_CONTROLS)
    public void setControls(ReactExoplayerView reactExoplayerView, boolean z) {
        reactExoplayerView.setControls(z);
    }

    @ReactProp(name = PROP_BUFFER_CONFIG)
    public void setBufferConfig(ReactExoplayerView reactExoplayerView, @Nullable ReadableMap readableMap) {
        if (readableMap != null) {
            reactExoplayerView.setBufferConfig(readableMap.hasKey(PROP_BUFFER_CONFIG_MIN_BUFFER_MS) ? readableMap.getInt(PROP_BUFFER_CONFIG_MIN_BUFFER_MS) : 15000, readableMap.hasKey(PROP_BUFFER_CONFIG_MAX_BUFFER_MS) ? readableMap.getInt(PROP_BUFFER_CONFIG_MAX_BUFFER_MS) : DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, readableMap.hasKey(PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_MS) ? readableMap.getInt(PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_MS) : DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, readableMap.hasKey(PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS) ? readableMap.getInt(PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS) : 5000);
        }
    }

    private boolean startsWithValidScheme(String str) {
        return str.startsWith("http://") || str.startsWith("https://") || str.startsWith(RNFetchBlobConst.FILE_PREFIX_CONTENT) || str.startsWith("file://") || str.startsWith("asset://");
    }

    private int convertToIntDef(String str) {
        if (!TextUtils.isEmpty(str)) {
            return ResizeMode.toResizeMode(Integer.parseInt(str));
        }
        return 0;
    }

    public static Map<String, String> toStringMap(@Nullable ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        if (!keySetIterator.hasNextKey()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            hashMap.put(nextKey, readableMap.getString(nextKey));
        }
        return hashMap;
    }
}
