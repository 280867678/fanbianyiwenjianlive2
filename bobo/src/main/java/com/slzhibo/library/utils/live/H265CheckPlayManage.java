package com.slzhibo.library.utils.live;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class H265CheckPlayManage {
    private IMediaPlayer ijkMediaPlayer = createPlayer();

    public void startCheckPlay(Context context) {
        if (this.ijkMediaPlayer != null) {
            LogManager.t("H265CheckPlayManage>>");
            try {
                this.ijkMediaPlayer.setDataSource(context, Uri.parse(getModelFilePath(context, "hevc.flv")));
                this.ijkMediaPlayer.prepareAsync();
                setMute(true);
                this.ijkMediaPlayer.setOnPreparedListener(new IMediaPlayer.OnPreparedListener() {
                    /* class com.slzhibo.library.utils.live.H265CheckPlayManage.AnonymousClass1 */

                    @Override // com.tomato.ijk.media.player.IMediaPlayer.OnPreparedListener
                    public void onPrepared(IMediaPlayer iMediaPlayer) {
                        H265CheckPlayManage.this.ijkMediaPlayer.start();
                    }
                });
            } catch (Exception unused) {
            }
            this.ijkMediaPlayer.setOnInfoListener(new IMediaPlayer.OnInfoListener() {
                /* class com.slzhibo.library.utils.live.H265CheckPlayManage.AnonymousClass2 */

                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
                public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
                    LogManager.t("H265CheckPlayManage 拉流监听 :" + i + ",extra = " + i2);
                    if (i == 3 || i == 10002) {
                        SysConfigInfoManager.getInstance().setEnableH265checkPlay(true);
                    }
                    return true;
                }
            });
            this.ijkMediaPlayer.setOnErrorListener(new IMediaPlayer.OnErrorListener() {
                /* class com.slzhibo.library.utils.live.H265CheckPlayManage.AnonymousClass3 */

                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
                public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
                    LogManager.t("H265CheckPlayManage onError ===> what = " + i + ",extra = " + i2);
                    SysConfigInfoManager.getInstance().setEnableH265checkPlay(false);
                    return true;
                }
            });
            this.ijkMediaPlayer.setOnCompletionListener(new IMediaPlayer.OnCompletionListener() {
                /* class com.slzhibo.library.utils.live.H265CheckPlayManage.AnonymousClass4 */

                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnCompletionListener
                public void onCompletion(IMediaPlayer iMediaPlayer) {
                    LogManager.t("H265CheckPlayManage onCompletion >>> ");
                    H265CheckPlayManage.this.stopCheckPlay();
                }
            });
        }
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
        IjkMediaPlayer ijkMediaPlayer2 = new IjkMediaPlayer();
        IjkMediaPlayer.native_setLogLevel(3);
        ijkMediaPlayer2.setOption(4, "mediacodec", 1);
        ijkMediaPlayer2.setOption(4, "mediacodec_all_videos", 1);
        ijkMediaPlayer2.setOption(4, "mediacodec_hevc", 1);
        ijkMediaPlayer2.setOption(4, "opensles", 0);
        if (TextUtils.isEmpty("")) {
            ijkMediaPlayer2.setOption(4, "overlay-format", 842225234);
        } else {
            ijkMediaPlayer2.setOption(4, "overlay-format", "");
        }
        ijkMediaPlayer2.setOption(4, "framedrop", 1);
        ijkMediaPlayer2.setOption(4, "start-on-prepared", 0);
        ijkMediaPlayer2.setOption(1, "http-detect-range-support", 0);
        ijkMediaPlayer2.setOption(1, "analyzemaxduration", 100);
        ijkMediaPlayer2.setOption(1, "probesize", 10240);
        ijkMediaPlayer2.setOption(1, "flush_packets", 1);
        ijkMediaPlayer2.setOption(4, "packet-buffering", 0);
        ijkMediaPlayer2.setOption(2, "skip_loop_filter", 0);
        return ijkMediaPlayer2;
    }

    public String getModelFilePath(Context context, String str) {
        copyFileIfNeed(context, str);
        return context.getFilesDir().getAbsolutePath() + File.separator + str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0073 A[SYNTHETIC, Splitter:B:40:0x0073] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0089 A[SYNTHETIC, Splitter:B:50:0x0089] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0093 A[SYNTHETIC, Splitter:B:55:0x0093] */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    private void copyFileIfNeed(Context context, String str) {
        InputStream inputStream;
        Throwable th;
        IOException e;
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(context.getFilesDir(), str);
            InputStream open = context.getAssets().open(str);
            try {
                if (file.length() != ((long) open.available())) {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        for (int read = open.read(bArr); read > 0; read = open.read(bArr)) {
                            fileOutputStream2.write(bArr, 0, read);
                        }
                        fileOutputStream2.flush();
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        if (open != null) {
                            try {
                                open.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                    } catch (IOException e4) {
                        inputStream = open;
                        e = e4;
                        fileOutputStream = fileOutputStream2;
                        try {
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        inputStream = open;
                        th = th3;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                        }
                        if (inputStream != null) {
                        }
                        throw th;
                    }
                } else if (open != null) {
                    try {
                        open.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
            } catch (IOException e9) {
                inputStream = open;
                e = e9;
                e.printStackTrace();
                if (fileOutputStream != null) {
                }
                if (inputStream != null) {
                }
            } catch (Throwable th4) {
                inputStream = open;
                th = th4;
                if (fileOutputStream != null) {
                }
                if (inputStream != null) {
                }
                throw th;
            }
        } catch (IOException e10) {
            e = e10;
            inputStream = null;
            e.printStackTrace();
            if (fileOutputStream != null) {
            }
            if (inputStream != null) {
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            if (fileOutputStream != null) {
            }
            if (inputStream != null) {
            }
            throw th;
        }
    }
}
