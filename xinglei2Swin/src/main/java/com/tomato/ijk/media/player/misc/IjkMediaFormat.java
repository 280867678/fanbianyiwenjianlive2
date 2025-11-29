package com.tomato.ijk.media.player.misc;

import android.annotation.TargetApi;
import android.text.TextUtils;
import com.tomato.ijk.media.player.IjkMediaMeta.IjkStreamMeta;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class IjkMediaFormat implements IMediaFormat {
    public static final String CODEC_NAME_H264 = "h264";
    public static final String KEY_IJK_BIT_RATE_UI = "ijk-bit-rate-ui";
    public static final String KEY_IJK_CHANNEL_UI = "ijk-channel-ui";
    public static final String KEY_IJK_CODEC_LONG_NAME_UI = "ijk-codec-long-name-ui";
    public static final String KEY_IJK_CODEC_NAME_UI = "ijk-codec-name-ui";
    public static final String KEY_IJK_CODEC_PIXEL_FORMAT_UI = "ijk-pixel-format-ui";
    public static final String KEY_IJK_CODEC_PROFILE_LEVEL_UI = "ijk-profile-level-ui";
    public static final String KEY_IJK_FRAME_RATE_UI = "ijk-frame-rate-ui";
    public static final String KEY_IJK_RESOLUTION_UI = "ijk-resolution-ui";
    public static final String KEY_IJK_SAMPLE_RATE_UI = "ijk-sample-rate-ui";
    private static final Map<String, Formatter> sFormatterMap = new HashMap();
    public final IjkStreamMeta mMediaFormat;

    private static abstract class Formatter {
        protected abstract String doFormat(IjkMediaFormat ijkMediaFormat);

        protected String getDefaultString() {
            return "N/A";
        }

        private Formatter() {
        }

        public String format(IjkMediaFormat ijkMediaFormat) {
            ijkMediaFormat = doFormat(ijkMediaFormat);
            return TextUtils.isEmpty(ijkMediaFormat) ? getDefaultString() : ijkMediaFormat;
        }
    }

    public IjkMediaFormat(IjkStreamMeta ijkStreamMeta) {
        sFormatterMap.put("ijk-codec-long-name-ui", new Formatter() {
            public String doFormat(IjkMediaFormat ijkMediaFormat) {
                return IjkMediaFormat.this.mMediaFormat.getString("codec_long_name");
            }
        });
        sFormatterMap.put("ijk-codec-name-ui", new Formatter() {
            public String doFormat(IjkMediaFormat ijkMediaFormat) {
                return IjkMediaFormat.this.mMediaFormat.getString("codec_name");
            }
        });
        sFormatterMap.put("ijk-bit-rate-ui", new Formatter() {
            protected String doFormat(IjkMediaFormat ijkMediaFormat) {
                ijkMediaFormat = ijkMediaFormat.getInteger("bitrate");
                if (ijkMediaFormat <= null) {
                    return null;
                }
                if (ijkMediaFormat < 1000) {
                    return String.format(Locale.US, "%d bit/s", new Object[]{Integer.valueOf(ijkMediaFormat)});
                }
                return String.format(Locale.US, "%d kb/s", new Object[]{Integer.valueOf(ijkMediaFormat / 1000)});
            }
        });
        sFormatterMap.put("ijk-profile-level-ui", new Formatter() {
            protected String doFormat(IjkMediaFormat ijkMediaFormat) {
                String str;
                switch (ijkMediaFormat.getInteger("codec_profile_id")) {
                    case 44:
                        str = "CAVLC 4:4:4";
                        break;
                    case 66:
                        str = "Baseline";
                        break;
                    case 77:
                        str = "Main";
                        break;
                    case 88:
                        str = "Extended";
                        break;
                    case 100:
                        str = "High";
                        break;
                    case 110:
                        str = "High 10";
                        break;
                    case 122:
                        str = "High 4:2:2";
                        break;
                    case 144:
                        str = "High 4:4:4";
                        break;
                    case 244:
                        str = "High 4:4:4 Predictive";
                        break;
                    case 578:
                        str = "Constrained Baseline";
                        break;
                    case 2158:
                        str = "High 10 Intra";
                        break;
                    case 2170:
                        str = "High 4:2:2 Intra";
                        break;
                    case 2292:
                        str = "High 4:4:4 Intra";
                        break;
                    default:
                        return null;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                Object string = ijkMediaFormat.getString("codec_name");
                if (!TextUtils.isEmpty(string) && string.equalsIgnoreCase("h264")) {
                    ijkMediaFormat = ijkMediaFormat.getInteger("codec_level");
                    if (ijkMediaFormat < 10) {
                        return stringBuilder.toString();
                    }
                    stringBuilder.append(" Profile Level ");
                    stringBuilder.append((ijkMediaFormat / 10) % 10);
                    ijkMediaFormat %= 10;
                    if (ijkMediaFormat != null) {
                        stringBuilder.append(".");
                        stringBuilder.append(ijkMediaFormat);
                    }
                }
                return stringBuilder.toString();
            }
        });
        sFormatterMap.put("ijk-pixel-format-ui", new Formatter() {
            protected String doFormat(IjkMediaFormat ijkMediaFormat) {
                return ijkMediaFormat.getString("codec_pixel_format");
            }
        });
        sFormatterMap.put("ijk-resolution-ui", new Formatter() {
            protected String doFormat(IjkMediaFormat ijkMediaFormat) {
                int integer = ijkMediaFormat.getInteger("width");
                int integer2 = ijkMediaFormat.getInteger("height");
                int integer3 = ijkMediaFormat.getInteger("sar_num");
                ijkMediaFormat = ijkMediaFormat.getInteger("sar_den");
                if (integer > 0) {
                    if (integer2 > 0) {
                        if (integer3 > 0) {
                            if (ijkMediaFormat > null) {
                                return String.format(Locale.US, "%d x %d [SAR %d:%d]", new Object[]{Integer.valueOf(integer), Integer.valueOf(integer2), Integer.valueOf(integer3), Integer.valueOf(ijkMediaFormat)});
                            }
                        }
                        return String.format(Locale.US, "%d x %d", new Object[]{Integer.valueOf(integer), Integer.valueOf(integer2)});
                    }
                }
                return null;
            }
        });
        sFormatterMap.put("ijk-frame-rate-ui", new Formatter() {
            protected String doFormat(IjkMediaFormat ijkMediaFormat) {
                int integer = ijkMediaFormat.getInteger("fps_num");
                ijkMediaFormat = ijkMediaFormat.getInteger("fps_den");
                if (integer > 0) {
                    if (ijkMediaFormat > null) {
                        return String.valueOf(((float) integer) / ((float) ijkMediaFormat));
                    }
                }
                return null;
            }
        });
        sFormatterMap.put("ijk-sample-rate-ui", new Formatter() {
            protected String doFormat(IjkMediaFormat ijkMediaFormat) {
                if (ijkMediaFormat.getInteger("sample_rate") <= null) {
                    return null;
                }
                return String.format(Locale.US, "%d Hz", new Object[]{Integer.valueOf(ijkMediaFormat)});
            }
        });
        sFormatterMap.put("ijk-channel-ui", new Formatter() {
            protected String doFormat(IjkMediaFormat ijkMediaFormat) {
                ijkMediaFormat = ijkMediaFormat.getInteger("channel_layout");
                if (ijkMediaFormat <= null) {
                    return null;
                }
                long j = (long) ijkMediaFormat;
                if (j == 4) {
                    return "mono";
                }
                if (j == 3) {
                    return "stereo";
                }
                return String.format(Locale.US, "%x", new Object[]{Integer.valueOf(ijkMediaFormat)});
            }
        });
        this.mMediaFormat = ijkStreamMeta;
    }

    @TargetApi(16)
    public int getInteger(String str) {
        IjkStreamMeta ijkStreamMeta = this.mMediaFormat;
        if (ijkStreamMeta == null) {
            return null;
        }
        return ijkStreamMeta.getInt(str);
    }

    public String getString(String str) {
        if (this.mMediaFormat == null) {
            return null;
        }
        if (sFormatterMap.containsKey(str)) {
            return ((Formatter) sFormatterMap.get(str)).format(this);
        }
        return this.mMediaFormat.getString(str);
    }
}
