package com.umeng.socialize;

import android.text.TextUtils;
import com.umeng.socialize.media.C16382g;
import com.umeng.socialize.media.C16383h;
import com.umeng.socialize.media.C16384i;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.media.C16386k;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMediaObject;
import java.io.File;

/* loaded from: classes5.dex */
public class ShareContent {
    public static final int EMOJI_STYLE = 64;
    public static final int ERROR_STYLE = 0;
    public static final int FILE_STYLE = 32;
    public static final int IMAGE_STYLE = 2;
    public static final int MINAPP_STYLE = 128;
    public static final int MUSIC_STYLE = 4;
    public static final int TEXT_IMAGE_STYLE = 3;
    public static final int TEXT_STYLE = 1;
    public static final int VIDEO_STYLE = 8;
    public static final int WEB_STYLE = 16;
    public File app;
    public File file;
    public UMediaObject mExtra;
    public String mFollow;
    public UMediaObject mMedia;
    public String subject = "";
    public String mText = "";

    public int getShareType() {
        if (this.mMedia == null && this.mExtra == null && this.file == null) {
            return TextUtils.isEmpty(this.mText) ? 0 : 1;
        }
        if (this.file != null) {
            return 32;
        }
        UMediaObject uMediaObject = this.mMedia;
        if (uMediaObject != null) {
            if (uMediaObject instanceof C16382g) {
                return 64;
            }
            if (uMediaObject instanceof UMImage) {
                return TextUtils.isEmpty(this.mText) ? 2 : 3;
            }
            if (uMediaObject instanceof C16386k) {
                return 4;
            }
            if (uMediaObject instanceof C16384i) {
                return 8;
            }
            if (uMediaObject instanceof C16385j) {
                return 16;
            }
            if (uMediaObject instanceof C16383h) {
                return 128;
            }
        }
        return 0;
    }
}
