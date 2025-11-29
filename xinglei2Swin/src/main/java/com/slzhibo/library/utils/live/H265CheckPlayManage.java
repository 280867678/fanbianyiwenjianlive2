package com.slzhibo.library.utils.live;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.utils.LogManager;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class H265CheckPlayManage {
    private IMediaPlayer ijkMediaPlayer = createPlayer();

    public void startCheckPlay(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.ijkMediaPlayer;
        if (r0 == 0) goto L_0x0049;
    L_0x0004:
        r0 = "H265CheckPlayManage>>";
        com.slzhibo.library.utils.LogManager.t(r0);
        r0 = "hevc.flv";	 Catch:{ Exception -> 0x002b }
        r0 = r2.getModelFilePath(r3, r0);	 Catch:{ Exception -> 0x002b }
        r0 = android.net.Uri.parse(r0);	 Catch:{ Exception -> 0x002b }
        r1 = r2.ijkMediaPlayer;	 Catch:{ Exception -> 0x002b }
        r1.setDataSource(r3, r0);	 Catch:{ Exception -> 0x002b }
        r3 = r2.ijkMediaPlayer;	 Catch:{ Exception -> 0x002b }
        r3.prepareAsync();	 Catch:{ Exception -> 0x002b }
        r3 = 1;	 Catch:{ Exception -> 0x002b }
        r2.setMute(r3);	 Catch:{ Exception -> 0x002b }
        r3 = r2.ijkMediaPlayer;	 Catch:{ Exception -> 0x002b }
        r0 = new com.slzhibo.library.utils.live.H265CheckPlayManage$1;	 Catch:{ Exception -> 0x002b }
        r0.<init>();	 Catch:{ Exception -> 0x002b }
        r3.setOnPreparedListener(r0);	 Catch:{ Exception -> 0x002b }
    L_0x002b:
        r3 = r2.ijkMediaPlayer;
        r0 = new com.slzhibo.library.utils.live.H265CheckPlayManage$2;
        r0.<init>();
        r3.setOnInfoListener(r0);
        r3 = r2.ijkMediaPlayer;
        r0 = new com.slzhibo.library.utils.live.H265CheckPlayManage$3;
        r0.<init>();
        r3.setOnErrorListener(r0);
        r3 = r2.ijkMediaPlayer;
        r0 = new com.slzhibo.library.utils.live.H265CheckPlayManage$4;
        r0.<init>();
        r3.setOnCompletionListener(r0);
    L_0x0049:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.H265CheckPlayManage.startCheckPlay(android.content.Context):void");
    }

    public void stopCheckPlay() {
        IMediaPlayer iMediaPlayer = this.ijkMediaPlayer;
        if (iMediaPlayer != null && iMediaPlayer.isPlaying()) {
            LogManager.t("H265CheckPlayManage stopCheckPlay ");
            this.ijkMediaPlayer.stop();
            this.ijkMediaPlayer.release();
            this.ijkMediaPlayer = null;
        }
    }

    private void setMute(boolean z) {
        IMediaPlayer iMediaPlayer = this.ijkMediaPlayer;
        if (iMediaPlayer == null) {
            return;
        }
        if (z) {
            iMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            iMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    private IMediaPlayer createPlayer() {
        IMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        IjkMediaPlayer.native_setLogLevel(3);
        ijkMediaPlayer.setOption(4, "mediacodec", 1);
        ijkMediaPlayer.setOption(4, "mediacodec_all_videos", 1);
        ijkMediaPlayer.setOption(4, "mediacodec_hevc", 1);
        ijkMediaPlayer.setOption(4, "opensles", 0);
        String str = "";
        String str2 = "overlay-format";
        if (TextUtils.isEmpty(str)) {
            ijkMediaPlayer.setOption(4, str2, 842225234);
        } else {
            ijkMediaPlayer.setOption(4, str2, str);
        }
        ijkMediaPlayer.setOption(4, "framedrop", 1);
        ijkMediaPlayer.setOption(4, "start-on-prepared", 0);
        ijkMediaPlayer.setOption(1, "http-detect-range-support", 0);
        ijkMediaPlayer.setOption(1, "analyzemaxduration", 100);
        ijkMediaPlayer.setOption(1, "probesize", 10240);
        ijkMediaPlayer.setOption(1, "flush_packets", 1);
        ijkMediaPlayer.setOption(4, "packet-buffering", 0);
        ijkMediaPlayer.setOption(2, "skip_loop_filter", 0);
        return ijkMediaPlayer;
    }

    public String getModelFilePath(Context context, String str) {
        copyFileIfNeed(context, str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getFilesDir().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    private void copyFileIfNeed(Context context, String str) {
        String str2;
        OutputStream outputStream = null;
        try {
            File file = new File(context.getFilesDir(), str);
            context = context.getAssets().open(str);
            try {
                if (file.length() == ((long) context.available())) {
                    if (context != null) {
                        try {
                            context.close();
                        } catch (Context context2) {
                            context2.printStackTrace();
                        }
                    }
                    return;
                }
                str = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    for (int read = context2.read(bArr); read > 0; read = context2.read(bArr)) {
                        str.write(bArr, 0, read);
                    }
                    str.flush();
                    try {
                        str.close();
                    } catch (String str3) {
                        str3.printStackTrace();
                    }
                    if (context2 != null) {
                        try {
                            context2.close();
                        } catch (Context context22) {
                            context22.printStackTrace();
                        }
                    }
                } catch (IOException e) {
                    str2 = str3;
                    str3 = context22;
                    context22 = e;
                    outputStream = str2;
                    try {
                        context22.printStackTrace();
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Context context222) {
                                context222.printStackTrace();
                            }
                        }
                        if (str3 != null) {
                            str3.close();
                        }
                    } catch (Throwable th) {
                        context222 = th;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (str3 != null) {
                            try {
                                str3.close();
                            } catch (String str32) {
                                str32.printStackTrace();
                            }
                        }
                        throw context222;
                    }
                } catch (Throwable th2) {
                    str2 = str32;
                    str32 = context222;
                    context222 = th2;
                    outputStream = str2;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (str32 != null) {
                        str32.close();
                    }
                    throw context222;
                }
            } catch (String str322) {
                str2 = str322;
                str322 = context222;
                context222 = str2;
                context222.printStackTrace();
                if (outputStream != null) {
                    outputStream.close();
                }
                if (str322 != null) {
                    str322.close();
                }
            } catch (String str3222) {
                str2 = str3222;
                str3222 = context222;
                context222 = str2;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (str3222 != null) {
                    str3222.close();
                }
                throw context222;
            }
        } catch (IOException e3) {
            context222 = e3;
            str3222 = null;
            context222.printStackTrace();
            if (outputStream != null) {
                outputStream.close();
            }
            if (str3222 != null) {
                str3222.close();
            }
        } catch (Throwable th3) {
            context222 = th3;
            str3222 = null;
            if (outputStream != null) {
                outputStream.close();
            }
            if (str3222 != null) {
                str3222.close();
            }
            throw context222;
        }
    }
}
