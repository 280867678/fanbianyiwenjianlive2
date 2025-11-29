package org.bouncycastle.crypto.engines;

import com.facebook.stetho.dumpapp.Framer;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import java.lang.reflect.Array;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.eclipse.jetty.http.HttpTokens;

public class RijndaelEngine implements BlockCipher {
    private static final int MAXKC = 64;
    private static final int MAXROUNDS = 14;
    private static final byte[] S = new byte[]{(byte) 99, (byte) 124, (byte) 119, (byte) 123, (byte) -14, (byte) 107, (byte) 111, (byte) -59, TarConstants.LF_NORMAL, (byte) 1, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 43, (byte) -2, (byte) -41, (byte) -85, (byte) 118, (byte) -54, (byte) -126, (byte) -55, (byte) 125, (byte) -6, (byte) 89, (byte) 71, (byte) -16, (byte) -83, (byte) -44, (byte) -94, (byte) -81, (byte) -100, (byte) -92, (byte) 114, (byte) -64, (byte) -73, (byte) -3, (byte) -109, (byte) 38, TarConstants.LF_FIFO, Utf8.REPLACEMENT_BYTE, (byte) -9, (byte) -52, TarConstants.LF_BLK, (byte) -91, (byte) -27, (byte) -15, (byte) 113, (byte) -40, (byte) 49, (byte) 21, (byte) 4, (byte) -57, (byte) 35, (byte) -61, (byte) 24, (byte) -106, (byte) 5, (byte) -102, (byte) 7, (byte) 18, ByteCompanionObject.MIN_VALUE, (byte) -30, (byte) -21, (byte) 39, (byte) -78, (byte) 117, (byte) 9, (byte) -125, (byte) 44, (byte) 26, (byte) 27, (byte) 110, (byte) 90, (byte) -96, (byte) 82, HttpTokens.SEMI_COLON, (byte) -42, (byte) -77, (byte) 41, (byte) -29, (byte) 47, (byte) -124, TarConstants.LF_GNUTYPE_SPARSE, (byte) -47, (byte) 0, (byte) -19, HttpTokens.SPACE, (byte) -4, (byte) -79, (byte) 91, (byte) 106, (byte) -53, (byte) -66, (byte) 57, (byte) 74, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -49, (byte) -48, (byte) -17, (byte) -86, (byte) -5, (byte) 67, (byte) 77, TarConstants.LF_CHR, (byte) -123, (byte) 69, (byte) -7, (byte) 2, ByteCompanionObject.MAX_VALUE, (byte) 80, (byte) 60, (byte) -97, (byte) -88, (byte) 81, (byte) -93, (byte) 64, (byte) -113, (byte) -110, (byte) -99, (byte) 56, (byte) -11, PSSSigner.TRAILER_IMPLICIT, (byte) -74, (byte) -38, Framer.ENTER_FRAME_PREFIX, Tnaf.POW_2_WIDTH, (byte) -1, (byte) -13, (byte) -46, (byte) -51, (byte) 12, (byte) 19, (byte) -20, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -105, (byte) 68, (byte) 23, (byte) -60, (byte) -89, (byte) 126, (byte) 61, (byte) 100, (byte) 93, (byte) 25, (byte) 115, (byte) 96, (byte) -127, (byte) 79, (byte) -36, (byte) 34, (byte) 42, (byte) -112, (byte) -120, (byte) 70, (byte) -18, (byte) -72, (byte) 20, (byte) -34, (byte) 94, (byte) 11, (byte) -37, (byte) -32, (byte) 50, HttpTokens.COLON, (byte) 10, (byte) 73, (byte) 6, (byte) 36, (byte) 92, (byte) -62, (byte) -45, (byte) -84, (byte) 98, (byte) -111, (byte) -107, (byte) -28, (byte) 121, (byte) -25, (byte) -56, TarConstants.LF_CONTIG, (byte) 109, (byte) -115, (byte) -43, (byte) 78, (byte) -87, (byte) 108, (byte) 86, (byte) -12, (byte) -22, (byte) 101, (byte) 122, (byte) -82, (byte) 8, (byte) -70, (byte) 120, (byte) 37, (byte) 46, (byte) 28, (byte) -90, (byte) -76, (byte) -58, (byte) -24, (byte) -35, (byte) 116, (byte) 31, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -67, (byte) -117, (byte) -118, (byte) 112, (byte) 62, (byte) -75, (byte) 102, (byte) 72, (byte) 3, (byte) -10, (byte) 14, (byte) 97, TarConstants.LF_DIR, (byte) 87, (byte) -71, (byte) -122, (byte) -63, (byte) 29, (byte) -98, (byte) -31, (byte) -8, (byte) -104, (byte) 17, (byte) 105, (byte) -39, (byte) -114, (byte) -108, (byte) -101, (byte) 30, (byte) -121, (byte) -23, (byte) -50, (byte) 85, (byte) 40, (byte) -33, (byte) -116, (byte) -95, (byte) -119, HttpTokens.CARRIAGE_RETURN, (byte) -65, (byte) -26, (byte) 66, (byte) 104, (byte) 65, (byte) -103, Framer.STDIN_FRAME_PREFIX, (byte) 15, (byte) -80, (byte) 84, (byte) -69, (byte) 22};
    private static final byte[] Si = new byte[]{(byte) 82, (byte) 9, (byte) 106, (byte) -43, TarConstants.LF_NORMAL, TarConstants.LF_FIFO, (byte) -91, (byte) 56, (byte) -65, (byte) 64, (byte) -93, (byte) -98, (byte) -127, (byte) -13, (byte) -41, (byte) -5, (byte) 124, (byte) -29, (byte) 57, (byte) -126, (byte) -101, (byte) 47, (byte) -1, (byte) -121, TarConstants.LF_BLK, (byte) -114, (byte) 67, (byte) 68, (byte) -60, (byte) -34, (byte) -23, (byte) -53, (byte) 84, (byte) 123, (byte) -108, (byte) 50, (byte) -90, (byte) -62, (byte) 35, (byte) 61, (byte) -18, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -107, (byte) 11, (byte) 66, (byte) -6, (byte) -61, (byte) 78, (byte) 8, (byte) 46, (byte) -95, (byte) 102, (byte) 40, (byte) -39, (byte) 36, (byte) -78, (byte) 118, (byte) 91, (byte) -94, (byte) 73, (byte) 109, (byte) -117, (byte) -47, (byte) 37, (byte) 114, (byte) -8, (byte) -10, (byte) 100, (byte) -122, (byte) 104, (byte) -104, (byte) 22, (byte) -44, (byte) -92, (byte) 92, (byte) -52, (byte) 93, (byte) 101, (byte) -74, (byte) -110, (byte) 108, (byte) 112, (byte) 72, (byte) 80, (byte) -3, (byte) -19, (byte) -71, (byte) -38, (byte) 94, (byte) 21, (byte) 70, (byte) 87, (byte) -89, (byte) -115, (byte) -99, (byte) -124, (byte) -112, (byte) -40, (byte) -85, (byte) 0, (byte) -116, PSSSigner.TRAILER_IMPLICIT, (byte) -45, (byte) 10, (byte) -9, (byte) -28, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 5, (byte) -72, (byte) -77, (byte) 69, (byte) 6, (byte) -48, (byte) 44, (byte) 30, (byte) -113, (byte) -54, Utf8.REPLACEMENT_BYTE, (byte) 15, (byte) 2, (byte) -63, (byte) -81, (byte) -67, (byte) 3, (byte) 1, (byte) 19, (byte) -118, (byte) 107, HttpTokens.COLON, (byte) -111, (byte) 17, (byte) 65, (byte) 79, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -36, (byte) -22, (byte) -105, (byte) -14, (byte) -49, (byte) -50, (byte) -16, (byte) -76, (byte) -26, (byte) 115, (byte) -106, (byte) -84, (byte) 116, (byte) 34, (byte) -25, (byte) -83, TarConstants.LF_DIR, (byte) -123, (byte) -30, (byte) -7, TarConstants.LF_CONTIG, (byte) -24, (byte) 28, (byte) 117, (byte) -33, (byte) 110, (byte) 71, (byte) -15, (byte) 26, (byte) 113, (byte) 29, (byte) 41, (byte) -59, (byte) -119, (byte) 111, (byte) -73, (byte) 98, (byte) 14, (byte) -86, (byte) 24, (byte) -66, (byte) 27, (byte) -4, (byte) 86, (byte) 62, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -58, (byte) -46, (byte) 121, HttpTokens.SPACE, (byte) -102, (byte) -37, (byte) -64, (byte) -2, (byte) 120, (byte) -51, (byte) 90, (byte) -12, (byte) 31, (byte) -35, (byte) -88, TarConstants.LF_CHR, (byte) -120, (byte) 7, (byte) -57, (byte) 49, (byte) -79, (byte) 18, Tnaf.POW_2_WIDTH, (byte) 89, (byte) 39, ByteCompanionObject.MIN_VALUE, (byte) -20, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 96, (byte) 81, ByteCompanionObject.MAX_VALUE, (byte) -87, (byte) 25, (byte) -75, (byte) 74, HttpTokens.CARRIAGE_RETURN, Framer.STDIN_FRAME_PREFIX, (byte) -27, (byte) 122, (byte) -97, (byte) -109, (byte) -55, (byte) -100, (byte) -17, (byte) -96, (byte) -32, HttpTokens.SEMI_COLON, (byte) 77, (byte) -82, (byte) 42, (byte) -11, (byte) -80, (byte) -56, (byte) -21, (byte) -69, (byte) 60, (byte) -125, TarConstants.LF_GNUTYPE_SPARSE, (byte) -103, (byte) 97, (byte) 23, (byte) 43, (byte) 4, (byte) 126, (byte) -70, (byte) 119, (byte) -42, (byte) 38, (byte) -31, (byte) 105, (byte) 20, (byte) 99, (byte) 85, Framer.ENTER_FRAME_PREFIX, (byte) 12, (byte) 125};
    private static final byte[] aLogtable = new byte[]{(byte) 0, (byte) 3, (byte) 5, (byte) 15, (byte) 17, TarConstants.LF_CHR, (byte) 85, (byte) -1, (byte) 26, (byte) 46, (byte) 114, (byte) -106, (byte) -95, (byte) -8, (byte) 19, TarConstants.LF_DIR, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -31, (byte) 56, (byte) 72, (byte) -40, (byte) 115, (byte) -107, (byte) -92, (byte) -9, (byte) 2, (byte) 6, (byte) 10, (byte) 30, (byte) 34, (byte) 102, (byte) -86, (byte) -27, TarConstants.LF_BLK, (byte) 92, (byte) -28, TarConstants.LF_CONTIG, (byte) 89, (byte) -21, (byte) 38, (byte) 106, (byte) -66, (byte) -39, (byte) 112, (byte) -112, (byte) -85, (byte) -26, (byte) 49, TarConstants.LF_GNUTYPE_SPARSE, (byte) -11, (byte) 4, (byte) 12, (byte) 20, (byte) 60, (byte) 68, (byte) -52, (byte) 79, (byte) -47, (byte) 104, (byte) -72, (byte) -45, (byte) 110, (byte) -78, (byte) -51, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -44, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -87, (byte) -32, HttpTokens.SEMI_COLON, (byte) 77, (byte) -41, (byte) 98, (byte) -90, (byte) -15, (byte) 8, (byte) 24, (byte) 40, (byte) 120, (byte) -120, (byte) -125, (byte) -98, (byte) -71, (byte) -48, (byte) 107, (byte) -67, (byte) -36, ByteCompanionObject.MAX_VALUE, (byte) -127, (byte) -104, (byte) -77, (byte) -50, (byte) 73, (byte) -37, (byte) 118, (byte) -102, (byte) -75, (byte) -60, (byte) 87, (byte) -7, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL, (byte) 80, (byte) -16, (byte) 11, (byte) 29, (byte) 39, (byte) 105, (byte) -69, (byte) -42, (byte) 97, (byte) -93, (byte) -2, (byte) 25, (byte) 43, (byte) 125, (byte) -121, (byte) -110, (byte) -83, (byte) -20, (byte) 47, (byte) 113, (byte) -109, (byte) -82, (byte) -23, HttpTokens.SPACE, (byte) 96, (byte) -96, (byte) -5, (byte) 22, HttpTokens.COLON, (byte) 78, (byte) -46, (byte) 109, (byte) -73, (byte) -62, (byte) 93, (byte) -25, (byte) 50, (byte) 86, (byte) -6, (byte) 21, Utf8.REPLACEMENT_BYTE, (byte) 65, (byte) -61, (byte) 94, (byte) -30, (byte) 61, (byte) 71, (byte) -55, (byte) 64, (byte) -64, (byte) 91, (byte) -19, (byte) 44, (byte) 116, (byte) -100, (byte) -65, (byte) -38, (byte) 117, (byte) -97, (byte) -70, (byte) -43, (byte) 100, (byte) -84, (byte) -17, (byte) 42, (byte) 126, (byte) -126, (byte) -99, PSSSigner.TRAILER_IMPLICIT, (byte) -33, (byte) 122, (byte) -114, (byte) -119, ByteCompanionObject.MIN_VALUE, (byte) -101, (byte) -74, (byte) -63, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -24, (byte) 35, (byte) 101, (byte) -81, (byte) -22, (byte) 37, (byte) 111, (byte) -79, (byte) -56, (byte) 67, (byte) -59, (byte) 84, (byte) -4, (byte) 31, Framer.ENTER_FRAME_PREFIX, (byte) 99, (byte) -91, (byte) -12, (byte) 7, (byte) 9, (byte) 27, Framer.STDIN_FRAME_PREFIX, (byte) 119, (byte) -103, (byte) -80, (byte) -53, (byte) 70, (byte) -54, (byte) 69, (byte) -49, (byte) 74, (byte) -34, (byte) 121, (byte) -117, (byte) -122, (byte) -111, (byte) -88, (byte) -29, (byte) 62, (byte) 66, (byte) -58, (byte) 81, (byte) -13, (byte) 14, (byte) 18, TarConstants.LF_FIFO, (byte) 90, (byte) -18, (byte) 41, (byte) 123, (byte) -115, (byte) -116, (byte) -113, (byte) -118, (byte) -123, (byte) -108, (byte) -89, (byte) -14, HttpTokens.CARRIAGE_RETURN, (byte) 23, (byte) 57, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -35, (byte) 124, (byte) -124, (byte) -105, (byte) -94, (byte) -3, (byte) 28, (byte) 36, (byte) 108, (byte) -76, (byte) -57, (byte) 82, (byte) -10, (byte) 1, (byte) 3, (byte) 5, (byte) 15, (byte) 17, TarConstants.LF_CHR, (byte) 85, (byte) -1, (byte) 26, (byte) 46, (byte) 114, (byte) -106, (byte) -95, (byte) -8, (byte) 19, TarConstants.LF_DIR, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -31, (byte) 56, (byte) 72, (byte) -40, (byte) 115, (byte) -107, (byte) -92, (byte) -9, (byte) 2, (byte) 6, (byte) 10, (byte) 30, (byte) 34, (byte) 102, (byte) -86, (byte) -27, TarConstants.LF_BLK, (byte) 92, (byte) -28, TarConstants.LF_CONTIG, (byte) 89, (byte) -21, (byte) 38, (byte) 106, (byte) -66, (byte) -39, (byte) 112, (byte) -112, (byte) -85, (byte) -26, (byte) 49, TarConstants.LF_GNUTYPE_SPARSE, (byte) -11, (byte) 4, (byte) 12, (byte) 20, (byte) 60, (byte) 68, (byte) -52, (byte) 79, (byte) -47, (byte) 104, (byte) -72, (byte) -45, (byte) 110, (byte) -78, (byte) -51, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -44, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -87, (byte) -32, HttpTokens.SEMI_COLON, (byte) 77, (byte) -41, (byte) 98, (byte) -90, (byte) -15, (byte) 8, (byte) 24, (byte) 40, (byte) 120, (byte) -120, (byte) -125, (byte) -98, (byte) -71, (byte) -48, (byte) 107, (byte) -67, (byte) -36, ByteCompanionObject.MAX_VALUE, (byte) -127, (byte) -104, (byte) -77, (byte) -50, (byte) 73, (byte) -37, (byte) 118, (byte) -102, (byte) -75, (byte) -60, (byte) 87, (byte) -7, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL, (byte) 80, (byte) -16, (byte) 11, (byte) 29, (byte) 39, (byte) 105, (byte) -69, (byte) -42, (byte) 97, (byte) -93, (byte) -2, (byte) 25, (byte) 43, (byte) 125, (byte) -121, (byte) -110, (byte) -83, (byte) -20, (byte) 47, (byte) 113, (byte) -109, (byte) -82, (byte) -23, HttpTokens.SPACE, (byte) 96, (byte) -96, (byte) -5, (byte) 22, HttpTokens.COLON, (byte) 78, (byte) -46, (byte) 109, (byte) -73, (byte) -62, (byte) 93, (byte) -25, (byte) 50, (byte) 86, (byte) -6, (byte) 21, Utf8.REPLACEMENT_BYTE, (byte) 65, (byte) -61, (byte) 94, (byte) -30, (byte) 61, (byte) 71, (byte) -55, (byte) 64, (byte) -64, (byte) 91, (byte) -19, (byte) 44, (byte) 116, (byte) -100, (byte) -65, (byte) -38, (byte) 117, (byte) -97, (byte) -70, (byte) -43, (byte) 100, (byte) -84, (byte) -17, (byte) 42, (byte) 126, (byte) -126, (byte) -99, PSSSigner.TRAILER_IMPLICIT, (byte) -33, (byte) 122, (byte) -114, (byte) -119, ByteCompanionObject.MIN_VALUE, (byte) -101, (byte) -74, (byte) -63, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -24, (byte) 35, (byte) 101, (byte) -81, (byte) -22, (byte) 37, (byte) 111, (byte) -79, (byte) -56, (byte) 67, (byte) -59, (byte) 84, (byte) -4, (byte) 31, Framer.ENTER_FRAME_PREFIX, (byte) 99, (byte) -91, (byte) -12, (byte) 7, (byte) 9, (byte) 27, Framer.STDIN_FRAME_PREFIX, (byte) 119, (byte) -103, (byte) -80, (byte) -53, (byte) 70, (byte) -54, (byte) 69, (byte) -49, (byte) 74, (byte) -34, (byte) 121, (byte) -117, (byte) -122, (byte) -111, (byte) -88, (byte) -29, (byte) 62, (byte) 66, (byte) -58, (byte) 81, (byte) -13, (byte) 14, (byte) 18, TarConstants.LF_FIFO, (byte) 90, (byte) -18, (byte) 41, (byte) 123, (byte) -115, (byte) -116, (byte) -113, (byte) -118, (byte) -123, (byte) -108, (byte) -89, (byte) -14, HttpTokens.CARRIAGE_RETURN, (byte) 23, (byte) 57, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -35, (byte) 124, (byte) -124, (byte) -105, (byte) -94, (byte) -3, (byte) 28, (byte) 36, (byte) 108, (byte) -76, (byte) -57, (byte) 82, (byte) -10, (byte) 1};
    private static final byte[] logtable = new byte[]{(byte) 0, (byte) 0, (byte) 25, (byte) 1, (byte) 50, (byte) 2, (byte) 26, (byte) -58, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -57, (byte) 27, (byte) 104, TarConstants.LF_CHR, (byte) -18, (byte) -33, (byte) 3, (byte) 100, (byte) 4, (byte) -32, (byte) 14, TarConstants.LF_BLK, (byte) -115, (byte) -127, (byte) -17, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 113, (byte) 8, (byte) -56, (byte) -8, (byte) 105, (byte) 28, (byte) -63, (byte) 125, (byte) -62, (byte) 29, (byte) -75, (byte) -7, (byte) -71, (byte) 39, (byte) 106, (byte) 77, (byte) -28, (byte) -90, (byte) 114, (byte) -102, (byte) -55, (byte) 9, (byte) 120, (byte) 101, (byte) 47, (byte) -118, (byte) 5, Framer.ENTER_FRAME_PREFIX, (byte) 15, (byte) -31, (byte) 36, (byte) 18, (byte) -16, (byte) -126, (byte) 69, TarConstants.LF_DIR, (byte) -109, (byte) -38, (byte) -114, (byte) -106, (byte) -113, (byte) -37, (byte) -67, TarConstants.LF_FIFO, (byte) -48, (byte) -50, (byte) -108, (byte) 19, (byte) 92, (byte) -46, (byte) -15, (byte) 64, (byte) 70, (byte) -125, (byte) 56, (byte) 102, (byte) -35, (byte) -3, TarConstants.LF_NORMAL, (byte) -65, (byte) 6, (byte) -117, (byte) 98, (byte) -77, (byte) 37, (byte) -30, (byte) -104, (byte) 34, (byte) -120, (byte) -111, Tnaf.POW_2_WIDTH, (byte) 126, (byte) 110, (byte) 72, (byte) -61, (byte) -93, (byte) -74, (byte) 30, (byte) 66, HttpTokens.COLON, (byte) 107, (byte) 40, (byte) 84, (byte) -6, (byte) -123, (byte) 61, (byte) -70, (byte) 43, (byte) 121, (byte) 10, (byte) 21, (byte) -101, (byte) -97, (byte) 94, (byte) -54, (byte) 78, (byte) -44, (byte) -84, (byte) -27, (byte) -13, (byte) 115, (byte) -89, (byte) 87, (byte) -81, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -88, (byte) 80, (byte) -12, (byte) -22, (byte) -42, (byte) 116, (byte) 79, (byte) -82, (byte) -23, (byte) -43, (byte) -25, (byte) -26, (byte) -83, (byte) -24, (byte) 44, (byte) -41, (byte) 117, (byte) 122, (byte) -21, (byte) 22, (byte) 11, (byte) -11, (byte) 89, (byte) -53, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -80, (byte) -100, (byte) -87, (byte) 81, (byte) -96, ByteCompanionObject.MAX_VALUE, (byte) 12, (byte) -10, (byte) 111, (byte) 23, (byte) -60, (byte) 73, (byte) -20, (byte) -40, (byte) 67, (byte) 31, Framer.STDIN_FRAME_PREFIX, (byte) -92, (byte) 118, (byte) 123, (byte) -73, (byte) -52, (byte) -69, (byte) 62, (byte) 90, (byte) -5, (byte) 96, (byte) -79, (byte) -122, HttpTokens.SEMI_COLON, (byte) 82, (byte) -95, (byte) 108, (byte) -86, (byte) 85, (byte) 41, (byte) -99, (byte) -105, (byte) -78, (byte) -121, (byte) -112, (byte) 97, (byte) -66, (byte) -36, (byte) -4, PSSSigner.TRAILER_IMPLICIT, (byte) -107, (byte) -49, (byte) -51, TarConstants.LF_CONTIG, Utf8.REPLACEMENT_BYTE, (byte) 91, (byte) -47, TarConstants.LF_GNUTYPE_SPARSE, (byte) 57, (byte) -124, (byte) 60, (byte) 65, (byte) -94, (byte) 109, (byte) 71, (byte) 20, (byte) 42, (byte) -98, (byte) 93, (byte) 86, (byte) -14, (byte) -45, (byte) -85, (byte) 68, (byte) 17, (byte) -110, (byte) -39, (byte) 35, HttpTokens.SPACE, (byte) 46, (byte) -119, (byte) -76, (byte) 124, (byte) -72, (byte) 38, (byte) 119, (byte) -103, (byte) -29, (byte) -91, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 74, (byte) -19, (byte) -34, (byte) -59, (byte) 49, (byte) -2, (byte) 24, HttpTokens.CARRIAGE_RETURN, (byte) 99, (byte) -116, ByteCompanionObject.MIN_VALUE, (byte) -64, (byte) -9, (byte) 112, (byte) 7};
    private static final int[] rcon = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, ErrorCode.NEEDDOWNLOAD_FALSE_1, 77, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, 47, 94, 188, 99, 198, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 53, 106, 212, 179, 125, 250, ErrorCode.DECOUPLE_TPATCH_FAIL, 197, ErrorCode.NEEDDOWNLOAD_6};
    static byte[][] shifts0 = new byte[][]{new byte[]{(byte) 0, (byte) 8, Tnaf.POW_2_WIDTH, (byte) 24}, new byte[]{(byte) 0, (byte) 8, Tnaf.POW_2_WIDTH, (byte) 24}, new byte[]{(byte) 0, (byte) 8, Tnaf.POW_2_WIDTH, (byte) 24}, new byte[]{(byte) 0, (byte) 8, Tnaf.POW_2_WIDTH, HttpTokens.SPACE}, new byte[]{(byte) 0, (byte) 8, (byte) 24, HttpTokens.SPACE}};
    static byte[][] shifts1 = new byte[][]{new byte[]{(byte) 0, (byte) 24, Tnaf.POW_2_WIDTH, (byte) 8}, new byte[]{(byte) 0, HttpTokens.SPACE, (byte) 24, Tnaf.POW_2_WIDTH}, new byte[]{(byte) 0, (byte) 40, HttpTokens.SPACE, (byte) 24}, new byte[]{(byte) 0, TarConstants.LF_NORMAL, (byte) 40, (byte) 24}, new byte[]{(byte) 0, (byte) 56, (byte) 40, HttpTokens.SPACE}};
    private long A0;
    private long A1;
    private long A2;
    private long A3;
    private int BC;
    private long BC_MASK;
    private int ROUNDS;
    private int blockBits;
    private boolean forEncryption;
    private byte[] shifts0SC;
    private byte[] shifts1SC;
    private long[][] workingKey;

    public RijndaelEngine() {
        this(128);
    }

    public RijndaelEngine(int i) {
        if (i == 128) {
            this.BC = 32;
            this.BC_MASK = BodyPartID.bodyIdMax;
            this.shifts0SC = shifts0[0];
            this.shifts1SC = shifts1[0];
        } else if (i == ErrorCode.STARTDOWNLOAD_1) {
            this.BC = 40;
            this.BC_MASK = 1099511627775L;
            this.shifts0SC = shifts0[1];
            this.shifts1SC = shifts1[1];
        } else if (i == 192) {
            this.BC = 48;
            this.BC_MASK = 281474976710655L;
            this.shifts0SC = shifts0[2];
            this.shifts1SC = shifts1[2];
        } else if (i == 224) {
            this.BC = 56;
            this.BC_MASK = 72057594037927935L;
            this.shifts0SC = shifts0[3];
            this.shifts1SC = shifts1[3];
        } else if (i == 256) {
            this.BC = 64;
            this.BC_MASK = -1;
            this.shifts0SC = shifts0[4];
            this.shifts1SC = shifts1[4];
        } else {
            throw new IllegalArgumentException("unknown blocksize to Rijndael");
        }
        this.blockBits = i;
    }

    private void InvMixColumn() {
        long j;
        RijndaelEngine rijndaelEngine = this;
        long j2 = 0;
        long j3 = 0;
        long j4 = j3;
        long j5 = j4;
        for (int i = 0; i < rijndaelEngine.BC; i += 8) {
            int i2 = (int) ((rijndaelEngine.A0 >> i) & 255);
            int i3 = (int) ((rijndaelEngine.A1 >> i) & 255);
            int i4 = (int) ((rijndaelEngine.A2 >> i) & 255);
            j = j5;
            int i5 = (int) ((rijndaelEngine.A3 >> i) & 255);
            int i6 = -1;
            i2 = i2 != 0 ? logtable[i2 & 255] & 255 : -1;
            i3 = i3 != 0 ? logtable[i3 & 255] & 255 : -1;
            int i7 = i4 != 0 ? logtable[i4 & 255] & 255 : -1;
            if (i5 != 0) {
                i6 = logtable[i5 & 255] & 255;
            }
            j2 |= ((long) ((((mul0xe(i2) ^ mul0xb(i3)) ^ mul0xd(i7)) ^ mul0x9(i6)) & 255)) << i;
            j3 |= ((long) ((((mul0xe(i3) ^ mul0xb(i7)) ^ mul0xd(i6)) ^ mul0x9(i2)) & 255)) << i;
            j4 |= ((long) ((((mul0xe(i7) ^ mul0xb(i6)) ^ mul0xd(i2)) ^ mul0x9(i3)) & 255)) << i;
            j5 = j | (((long) ((((mul0xe(i6) ^ mul0xb(i2)) ^ mul0xd(i3)) ^ mul0x9(i7)) & 255)) << i);
        }
        j = j5;
        rijndaelEngine.A0 = j2;
        rijndaelEngine.A1 = j3;
        rijndaelEngine.A2 = j4;
        rijndaelEngine.A3 = j;
    }

    private void KeyAddition(long[] jArr) {
        this.A0 ^= jArr[0];
        this.A1 ^= jArr[1];
        this.A2 ^= jArr[2];
        this.A3 ^= jArr[3];
    }

    private void MixColumn() {
        long j = 0;
        long j2 = 0;
        long j3 = j2;
        long j4 = j3;
        for (int i = 0; i < this.BC; i += 8) {
            int i2 = (int) ((r0.A0 >> i) & 255);
            int i3 = (int) ((r0.A1 >> i) & 255);
            int i4 = (int) ((r0.A2 >> i) & 255);
            int i5 = (int) ((r0.A3 >> i) & 255);
            j |= ((long) ((((mul0x2(i2) ^ mul0x3(i3)) ^ i4) ^ i5) & 255)) << i;
            j2 |= ((long) ((((mul0x2(i3) ^ mul0x3(i4)) ^ i5) ^ i2) & 255)) << i;
            j3 |= ((long) ((((mul0x2(i4) ^ mul0x3(i5)) ^ i2) ^ i3) & 255)) << i;
            j4 |= ((long) ((((mul0x2(i5) ^ mul0x3(i2)) ^ i3) ^ i4) & 255)) << i;
        }
        long j5 = j4;
        r0.A0 = j;
        r0.A1 = j2;
        r0.A2 = j3;
        r0.A3 = j5;
    }

    private void ShiftRow(byte[] bArr) {
        this.A1 = shift(this.A1, bArr[1]);
        this.A2 = shift(this.A2, bArr[2]);
        this.A3 = shift(this.A3, bArr[3]);
    }

    private void Substitution(byte[] bArr) {
        this.A0 = applyS(this.A0, bArr);
        this.A1 = applyS(this.A1, bArr);
        this.A2 = applyS(this.A2, bArr);
        this.A3 = applyS(this.A3, bArr);
    }

    private long applyS(long j, byte[] bArr) {
        long j2 = 0;
        for (int i = 0; i < this.BC; i += 8) {
            j2 |= ((long) (bArr[(int) ((j >> i) & 255)] & 255)) << i;
        }
        return j2;
    }

    private void decryptBlock(long[][] jArr) {
        KeyAddition(jArr[this.ROUNDS]);
        Substitution(Si);
        ShiftRow(this.shifts1SC);
        for (int i = this.ROUNDS - 1; i > 0; i--) {
            KeyAddition(jArr[i]);
            InvMixColumn();
            Substitution(Si);
            ShiftRow(this.shifts1SC);
        }
        KeyAddition(jArr[0]);
    }

    private void encryptBlock(long[][] jArr) {
        KeyAddition(jArr[0]);
        for (int i = 1; i < this.ROUNDS; i++) {
            Substitution(S);
            ShiftRow(this.shifts0SC);
            MixColumn();
            KeyAddition(jArr[i]);
        }
        Substitution(S);
        ShiftRow(this.shifts0SC);
        KeyAddition(jArr[this.ROUNDS]);
    }

    private long[][] generateWorkingKey(byte[] bArr) {
        int i;
        byte[][] bArr2;
        RijndaelEngine rijndaelEngine = this;
        byte[] bArr3 = bArr;
        int length = bArr3.length * 8;
        int i2 = 4;
        byte[][] bArr4 = (byte[][]) Array.newInstance(byte.class, new int[]{4, 64});
        long[][] jArr = (long[][]) Array.newInstance(long.class, new int[]{15, 4});
        if (length == 128) {
            i = 4;
        } else if (length == ErrorCode.STARTDOWNLOAD_1) {
            i = 5;
        } else if (length == 192) {
            i = 6;
        } else if (length == 224) {
            i = 7;
        } else if (length == 256) {
            i = 8;
        } else {
            throw new IllegalArgumentException("Key length not 128/160/192/224/256 bits.");
        }
        rijndaelEngine.ROUNDS = length >= rijndaelEngine.blockBits ? i + 6 : (rijndaelEngine.BC / 8) + 6;
        length = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr3.length) {
            int i5 = i4 + 1;
            bArr4[i3 % 4][i3 / 4] = bArr3[i4];
            i3++;
            i4 = i5;
        }
        int i6 = 0;
        i3 = 0;
        while (true) {
            i4 = 1;
            if (i6 >= i || i3 >= (rijndaelEngine.ROUNDS + 1) * (rijndaelEngine.BC / 8)) {
                bArr2 = bArr4;
                i6 = 0;
            } else {
                i4 = 0;
                for (i2 = 
/*
Method generation error in method: org.bouncycastle.crypto.engines.RijndaelEngine.generateWorkingKey(byte[]):long[][]
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r4_1 'i2' int) = (r4_0 'i2' int), (r4_7 'i2' int) binds: {(r4_7 'i2' int)=B:33:0x00a2, (r4_0 'i2' int)=B:25:0x0070} in method: org.bouncycastle.crypto.engines.RijndaelEngine.generateWorkingKey(byte[]):long[][]
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:128)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:174)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 25 more

*/

                private byte mul0x2(int i) {
                    return i != 0 ? aLogtable[(logtable[i] & 255) + 25] : (byte) 0;
                }

                private byte mul0x3(int i) {
                    return i != 0 ? aLogtable[(logtable[i] & 255) + 1] : (byte) 0;
                }

                private byte mul0x9(int i) {
                    return i >= 0 ? aLogtable[i + 199] : (byte) 0;
                }

                private byte mul0xb(int i) {
                    return i >= 0 ? aLogtable[i + 104] : (byte) 0;
                }

                private byte mul0xd(int i) {
                    return i >= 0 ? aLogtable[i + ErrorCode.TPATCH_FAIL] : (byte) 0;
                }

                private byte mul0xe(int i) {
                    return i >= 0 ? aLogtable[i + ErrorCode.EXCEED_LZMA_RETRY_NUM] : (byte) 0;
                }

                private void packBlock(byte[] bArr, int i) {
                    for (int i2 = 0; i2 != this.BC; i2 += 8) {
                        int i3 = i + 1;
                        bArr[i] = (byte) ((int) (this.A0 >> i2));
                        i = i3 + 1;
                        bArr[i3] = (byte) ((int) (this.A1 >> i2));
                        i3 = i + 1;
                        bArr[i] = (byte) ((int) (this.A2 >> i2));
                        i = i3 + 1;
                        bArr[i3] = (byte) ((int) (this.A3 >> i2));
                    }
                }

                private long shift(long j, int i) {
                    return ((j << (this.BC - i)) | (j >>> i)) & this.BC_MASK;
                }

                private void unpackBlock(byte[] bArr, int i) {
                    int i2 = i + 1;
                    this.A0 = (long) (bArr[i] & 255);
                    i = i2 + 1;
                    this.A1 = (long) (bArr[i2] & 255);
                    i2 = i + 1;
                    this.A2 = (long) (bArr[i] & 255);
                    i = i2 + 1;
                    this.A3 = (long) (bArr[i2] & 255);
                    for (i2 = 8; i2 != this.BC; i2 += 8) {
                        int i3 = i + 1;
                        this.A0 |= ((long) (bArr[i] & 255)) << i2;
                        i = i3 + 1;
                        this.A1 |= ((long) (bArr[i3] & 255)) << i2;
                        i3 = i + 1;
                        this.A2 |= ((long) (bArr[i] & 255)) << i2;
                        i = i3 + 1;
                        this.A3 |= ((long) (bArr[i3] & 255)) << i2;
                    }
                }

                public String getAlgorithmName() {
                    return "Rijndael";
                }

                public int getBlockSize() {
                    return this.BC / 2;
                }

                public void init(boolean z, CipherParameters cipherParameters) {
                    if (cipherParameters instanceof KeyParameter) {
                        this.workingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey());
                        this.forEncryption = z;
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("invalid parameter passed to Rijndael init - ");
                    stringBuilder.append(cipherParameters.getClass().getName());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }

                public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
                    if (this.workingKey != null) {
                        int i3 = this.BC;
                        if ((i3 / 2) + i > bArr.length) {
                            throw new DataLengthException("input buffer too short");
                        } else if ((i3 / 2) + i2 <= bArr2.length) {
                            boolean z = this.forEncryption;
                            unpackBlock(bArr, i);
                            long[][] jArr = this.workingKey;
                            if (z) {
                                encryptBlock(jArr);
                            } else {
                                decryptBlock(jArr);
                            }
                            packBlock(bArr2, i2);
                            return this.BC / 2;
                        } else {
                            throw new OutputLengthException("output buffer too short");
                        }
                    }
                    throw new IllegalStateException("Rijndael engine not initialised");
                }

                public void reset() {
                }
            }
