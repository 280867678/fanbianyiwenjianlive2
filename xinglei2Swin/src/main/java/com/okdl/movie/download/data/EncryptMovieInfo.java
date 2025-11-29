package com.okdl.movie.download.data;

import com.common.use.util.EncryptUtils;
import com.common.use.util.FileIOUtils;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import java.io.File;

public class EncryptMovieInfo {
    private final String ENCRYPT_IV = "53kldads";
    private final String ENCRYPT_PWD = "3.364+-1";
    private final String ENCRYPT_TRANSFORMATION = "DES/CBC/PKCS5Padding";
    public final String movieDataFileName = "movie_data_info.db";

    public boolean existFile(String str) {
        if (StringUtils.isEmpty(str) || FileUtils.isFileExists(str) == null) {
            return false;
        }
        return true;
    }

    public void writeMovieInfoSDCard(String str, String str2) {
        if (!StringUtils.isEmpty(str)) {
            str = EncryptUtils.encrypt3DES2HexString(str.getBytes(), "3.364+-1".getBytes(), "DES/CBC/PKCS5Padding", "53kldads".getBytes());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append("movie_data_info.db");
            FileIOUtils.writeFileFromBytesByStream(stringBuilder.toString(), str.getBytes());
        }
    }

    public String readMovieInfoSDCard(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(File.separator);
        stringBuilder.append("movie_data_info.db");
        str = stringBuilder.toString();
        if (!existFile(str)) {
            return null;
        }
        str = FileIOUtils.readFile2String(str);
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(EncryptUtils.decryptHexString3DES(str, "3.364+-1".getBytes(), "DES/CBC/PKCS5Padding", "53kldads".getBytes()));
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }
}
