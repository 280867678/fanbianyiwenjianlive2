package io.rx_cache2.internal.encrypt;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import javax.inject.Inject;

public final class FileEncryptor {
    private static final String SUFFIX_TMP = "-tmp";
    private final Encryptor encryptor;

    @Inject
    public FileEncryptor(Encryptor encryptor) {
        this.encryptor = encryptor;
    }

    public File encrypt(String str, File file) {
        if (!file.exists()) {
            return file;
        }
        String absolutePath = file.getAbsolutePath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(absolutePath);
        stringBuilder.append(SUFFIX_TMP);
        file = rename(file, new File(stringBuilder.toString()));
        File file2 = new File(absolutePath);
        this.encryptor.encrypt(str, file, file2);
        file.delete();
        return file2;
    }

    public File decrypt(String str, File file) {
        if (!file.exists()) {
            return file;
        }
        String absolutePath = file.getAbsolutePath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(absolutePath);
        stringBuilder.append(SUFFIX_TMP);
        File file2 = new File(stringBuilder.toString());
        this.encryptor.decrypt(str, file, file2);
        return file2;
    }

    private File rename(File file, File file2) {
        FileChannel channel;
        FileChannel fileChannel = null;
        try {
            channel = new FileInputStream(file).getChannel();
            try {
                fileChannel = new FileOutputStream(file2).getChannel();
                channel.transferTo(0, channel.size(), fileChannel);
                file.delete();
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (File file3) {
                        file3.printStackTrace();
                    }
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
            } catch (Exception e) {
                file3 = e;
                FileChannel fileChannel2 = channel;
                channel = fileChannel;
                fileChannel = fileChannel2;
                try {
                    file3.printStackTrace();
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return file2;
                } catch (Throwable th) {
                    file3 = th;
                    fileChannel2 = channel;
                    channel = fileChannel;
                    fileChannel = fileChannel2;
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (File file22) {
                            file22.printStackTrace();
                            throw file3;
                        }
                    }
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    throw file3;
                }
            } catch (Throwable th2) {
                file3 = th2;
                if (channel != null) {
                    channel.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
                throw file3;
            }
        } catch (Exception e2) {
            file3 = e2;
            channel = null;
            file3.printStackTrace();
            if (fileChannel != null) {
                fileChannel.close();
            }
            if (channel != null) {
                channel.close();
            }
            return file22;
        } catch (Throwable th3) {
            file3 = th3;
            channel = null;
            if (channel != null) {
                channel.close();
            }
            if (fileChannel != null) {
                fileChannel.close();
            }
            throw file3;
        }
        return file22;
    }
}
