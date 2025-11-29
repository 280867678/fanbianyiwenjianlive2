package com.seven.movie.hotfix.apk;

import android.os.Environment;
import com.common.use.util.FileUtils;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.common.BizCallback;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/hotfix/apk/ApkCtl;", "", "()V", "channelFileName", "", "apkTempPath", "channelFilePath", "fetchAndCreateChannelFile", "generateApkWithChannelFile", "", "srcApkPath", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ApkCtl {
    private final String channelFileName = "app.properties";

    private final String fetchAndCreateChannelFile() {
        InputStream resourceAsStream;
        BufferedReader bufferedReader;
        Exception exception;
        Throwable th;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/META-INF/");
        stringBuilder.append(this.channelFileName);
        String str = "";
        FileWriter fileWriter = null;
        try {
            resourceAsStream = getClass().getResourceAsStream(stringBuilder.toString());
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream));
            } catch (Exception e) {
                exception = e;
                bufferedReader = null;
                try {
                    exception.printStackTrace();
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e22) {
                            e22.printStackTrace();
                        }
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (Exception e222) {
                            e222.printStackTrace();
                        }
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e2222) {
                            e2222.printStackTrace();
                        }
                    }
                    if (resourceAsStream != null) {
                        try {
                            resourceAsStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                if (fileWriter != null) {
                    fileWriter.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                throw th;
            }
            try {
                Properties properties = new Properties();
                properties.load(bufferedReader);
                str = channelFilePath();
                Writer fileWriter2 = new FileWriter(str);
                try {
                    properties.store(fileWriter2, "app info");
                    try {
                        fileWriter2.close();
                    } catch (Exception e22222) {
                        e22222.printStackTrace();
                    }
                    try {
                        bufferedReader.close();
                    } catch (Exception e222222) {
                        e222222.printStackTrace();
                    }
                    if (resourceAsStream != null) {
                        try {
                            resourceAsStream.close();
                        } catch (Exception e32) {
                            e32.printStackTrace();
                        }
                    }
                } catch (Exception e2222222) {
                    exception = e2222222;
                    fileWriter = fileWriter2;
                    exception.printStackTrace();
                    if (fileWriter != null) {
                        fileWriter.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    return str;
                } catch (Throwable th4) {
                    th = th4;
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        fileWriter.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                exception = e4;
                exception.printStackTrace();
                if (fileWriter != null) {
                    fileWriter.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                return str;
            }
        } catch (Exception e322) {
            exception = e322;
            resourceAsStream = null;
            bufferedReader = resourceAsStream;
            exception.printStackTrace();
            if (fileWriter != null) {
                fileWriter.close();
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            return str;
        } catch (Throwable th5) {
            th = th5;
            resourceAsStream = null;
            bufferedReader = resourceAsStream;
            if (fileWriter != null) {
                fileWriter.close();
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            throw th;
        }
        return str;
    }

    public final void generateApkWithChannelFile(@NotNull String str, @Nullable BizCallback<Boolean> bizCallback) {
        Intrinsics.checkNotNullParameter(str, "srcApkPath");
        if (FileUtils.isFileExists(str)) {
            new Thread(new ApkCtl$generateApkWithChannelFile$1(this, bizCallback, str)).start();
            return;
        }
        if (bizCallback != null) {
            bizCallback.onError();
        }
    }

    private final String channelFilePath() {
        String apkTempPath = apkTempPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(apkTempPath);
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(this.channelFileName);
        apkTempPath = stringBuilder.toString();
        if (FileUtils.isFileExists(apkTempPath)) {
            FileUtils.delete(apkTempPath);
        }
        return apkTempPath;
    }

    private final String apkTempPath() {
        Values instance = Values.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "Values.getInstance()");
        String movieCachePath = instance.getMovieCachePath();
        StringBuilder stringBuilder = new StringBuilder();
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
        stringBuilder.append(externalStorageDirectory.getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(movieCachePath);
        stringBuilder.append(File.separator);
        stringBuilder.append("apk");
        movieCachePath = stringBuilder.toString();
        FileUtils.createOrExistsDir(movieCachePath);
        return movieCachePath;
    }
}
