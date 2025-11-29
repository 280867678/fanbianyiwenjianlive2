package org.bouncycastle.crypto.engines;

import com.facebook.stetho.dumpapp.Framer;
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
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import org.eclipse.jetty.http.HttpTokens;

public class DSTU7624Engine implements BlockCipher {
    private static final int ROUNDS_128 = 10;
    private static final int ROUNDS_256 = 14;
    private static final int ROUNDS_512 = 18;
    private static final byte[] S0 = new byte[]{(byte) -88, (byte) 67, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 6, (byte) 107, (byte) 117, (byte) 108, (byte) 89, (byte) 113, (byte) -33, (byte) -121, (byte) -107, (byte) 23, (byte) -16, (byte) -40, (byte) 9, (byte) 109, (byte) -13, (byte) 29, (byte) -53, (byte) -55, (byte) 77, (byte) 44, (byte) -81, (byte) 121, (byte) -32, (byte) -105, (byte) -3, (byte) 111, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 69, (byte) 57, (byte) 62, (byte) -35, (byte) -93, (byte) 79, (byte) -76, (byte) -74, (byte) -102, (byte) 14, (byte) 31, (byte) -65, (byte) 21, (byte) -31, (byte) 73, (byte) -46, (byte) -109, (byte) -58, (byte) -110, (byte) 114, (byte) -98, (byte) 97, (byte) -47, (byte) 99, (byte) -6, (byte) -18, (byte) -12, (byte) 25, (byte) -43, (byte) -83, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -92, (byte) -69, (byte) -95, (byte) -36, (byte) -14, (byte) -125, TarConstants.LF_CONTIG, (byte) 66, (byte) -28, (byte) 122, (byte) 50, (byte) -100, (byte) -52, (byte) -85, (byte) 74, (byte) -113, (byte) 110, (byte) 4, (byte) 39, (byte) 46, (byte) -25, (byte) -30, (byte) 90, (byte) -106, (byte) 22, (byte) 35, (byte) 43, (byte) -62, (byte) 101, (byte) 102, (byte) 15, PSSSigner.TRAILER_IMPLICIT, (byte) -87, (byte) 71, (byte) 65, TarConstants.LF_BLK, (byte) 72, (byte) -4, (byte) -73, (byte) 106, (byte) -120, (byte) -91, TarConstants.LF_GNUTYPE_SPARSE, (byte) -122, (byte) -7, (byte) 91, (byte) -37, (byte) 56, (byte) 123, (byte) -61, (byte) 30, (byte) 34, TarConstants.LF_CHR, (byte) 36, (byte) 40, TarConstants.LF_FIFO, (byte) -57, (byte) -78, HttpTokens.SEMI_COLON, (byte) -114, (byte) 119, (byte) -70, (byte) -11, (byte) 20, (byte) -97, (byte) 8, (byte) 85, (byte) -101, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -2, (byte) 96, (byte) 92, (byte) -38, (byte) 24, (byte) 70, (byte) -51, (byte) 125, Framer.ENTER_FRAME_PREFIX, (byte) -80, Utf8.REPLACEMENT_BYTE, (byte) 27, (byte) -119, (byte) -1, (byte) -21, (byte) -124, (byte) 105, HttpTokens.COLON, (byte) -99, (byte) -41, (byte) -45, (byte) 112, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 64, (byte) -75, (byte) -34, (byte) 93, TarConstants.LF_NORMAL, (byte) -111, (byte) -79, (byte) 120, (byte) 17, (byte) 1, (byte) -27, (byte) 0, (byte) 104, (byte) -104, (byte) -96, (byte) -59, (byte) 2, (byte) -90, (byte) 116, Framer.STDIN_FRAME_PREFIX, (byte) 11, (byte) -94, (byte) 118, (byte) -77, (byte) -66, (byte) -50, (byte) -67, (byte) -82, (byte) -23, (byte) -118, (byte) 49, (byte) 28, (byte) -20, (byte) -15, (byte) -103, (byte) -108, (byte) -86, (byte) -10, (byte) 38, (byte) 47, (byte) -17, (byte) -24, (byte) -116, TarConstants.LF_DIR, (byte) 3, (byte) -44, ByteCompanionObject.MAX_VALUE, (byte) -5, (byte) 5, (byte) -63, (byte) 94, (byte) -112, HttpTokens.SPACE, (byte) 61, (byte) -126, (byte) -9, (byte) -22, (byte) 10, HttpTokens.CARRIAGE_RETURN, (byte) 126, (byte) -8, (byte) 80, (byte) 26, (byte) -60, (byte) 7, (byte) 87, (byte) -72, (byte) 60, (byte) 98, (byte) -29, (byte) -56, (byte) -84, (byte) 82, (byte) 100, Tnaf.POW_2_WIDTH, (byte) -48, (byte) -39, (byte) 19, (byte) 12, (byte) 18, (byte) 41, (byte) 81, (byte) -71, (byte) -49, (byte) -42, (byte) 115, (byte) -115, (byte) -127, (byte) 84, (byte) -64, (byte) -19, (byte) 78, (byte) 68, (byte) -89, (byte) 42, (byte) -123, (byte) 37, (byte) -26, (byte) -54, (byte) 124, (byte) -117, (byte) 86, ByteCompanionObject.MIN_VALUE};
    private static final byte[] S1 = new byte[]{(byte) -50, (byte) -69, (byte) -21, (byte) -110, (byte) -22, (byte) -53, (byte) 19, (byte) -63, (byte) -23, HttpTokens.COLON, (byte) -42, (byte) -78, (byte) -46, (byte) -112, (byte) 23, (byte) -8, (byte) 66, (byte) 21, (byte) 86, (byte) -76, (byte) 101, (byte) 28, (byte) -120, (byte) 67, (byte) -59, (byte) 92, TarConstants.LF_FIFO, (byte) -70, (byte) -11, (byte) 87, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -115, (byte) 49, (byte) -10, (byte) 100, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -98, (byte) -12, (byte) 34, (byte) -86, (byte) 117, (byte) 15, (byte) 2, (byte) -79, (byte) -33, (byte) 109, (byte) 115, (byte) 77, (byte) 124, (byte) 38, (byte) 46, (byte) -9, (byte) 8, (byte) 93, (byte) 68, (byte) 62, (byte) -97, (byte) 20, (byte) -56, (byte) -82, (byte) 84, Tnaf.POW_2_WIDTH, (byte) -40, PSSSigner.TRAILER_IMPLICIT, (byte) 26, (byte) 107, (byte) 105, (byte) -13, (byte) -67, TarConstants.LF_CHR, (byte) -85, (byte) -6, (byte) -47, (byte) -101, (byte) 104, (byte) 78, (byte) 22, (byte) -107, (byte) -111, (byte) -18, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 99, (byte) -114, (byte) 91, (byte) -52, (byte) 60, (byte) 25, (byte) -95, (byte) -127, (byte) 73, (byte) 123, (byte) -39, (byte) 111, TarConstants.LF_CONTIG, (byte) 96, (byte) -54, (byte) -25, (byte) 43, (byte) 72, (byte) -3, (byte) -106, (byte) 69, (byte) -4, (byte) 65, (byte) 18, HttpTokens.CARRIAGE_RETURN, (byte) 121, (byte) -27, (byte) -119, (byte) -116, (byte) -29, HttpTokens.SPACE, TarConstants.LF_NORMAL, (byte) -36, (byte) -73, (byte) 108, (byte) 74, (byte) -75, Utf8.REPLACEMENT_BYTE, (byte) -105, (byte) -44, (byte) 98, Framer.STDIN_FRAME_PREFIX, (byte) 6, (byte) -92, (byte) -91, (byte) -125, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 42, (byte) -38, (byte) -55, (byte) 0, (byte) 126, (byte) -94, (byte) 85, (byte) -65, (byte) 17, (byte) -43, (byte) -100, (byte) -49, (byte) 14, (byte) 10, (byte) 61, (byte) 81, (byte) 125, (byte) -109, (byte) 27, (byte) -2, (byte) -60, (byte) 71, (byte) 9, (byte) -122, (byte) 11, (byte) -113, (byte) -99, (byte) 106, (byte) 7, (byte) -71, (byte) -80, (byte) -104, (byte) 24, (byte) 50, (byte) 113, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -17, HttpTokens.SEMI_COLON, (byte) 112, (byte) -96, (byte) -28, (byte) 64, (byte) -1, (byte) -61, (byte) -87, (byte) -26, (byte) 120, (byte) -7, (byte) -117, (byte) 70, ByteCompanionObject.MIN_VALUE, (byte) 30, (byte) 56, (byte) -31, (byte) -72, (byte) -88, (byte) -32, (byte) 12, (byte) 35, (byte) 118, (byte) 29, (byte) 37, (byte) 36, (byte) 5, (byte) -15, (byte) 110, (byte) -108, (byte) 40, (byte) -102, (byte) -124, (byte) -24, (byte) -93, (byte) 79, (byte) 119, (byte) -45, (byte) -123, (byte) -30, (byte) 82, (byte) -14, (byte) -126, (byte) 80, (byte) 122, (byte) 47, (byte) 116, TarConstants.LF_GNUTYPE_SPARSE, (byte) -77, (byte) 97, (byte) -81, (byte) 57, TarConstants.LF_DIR, (byte) -34, (byte) -51, (byte) 31, (byte) -103, (byte) -84, (byte) -83, (byte) 114, (byte) 44, (byte) -35, (byte) -48, (byte) -121, (byte) -66, (byte) 94, (byte) -90, (byte) -20, (byte) 4, (byte) -58, (byte) 3, TarConstants.LF_BLK, (byte) -5, (byte) -37, (byte) 89, (byte) -74, (byte) -62, (byte) 1, (byte) -16, (byte) 90, (byte) -19, (byte) -89, (byte) 102, Framer.ENTER_FRAME_PREFIX, ByteCompanionObject.MAX_VALUE, (byte) -118, (byte) 39, (byte) -57, (byte) -64, (byte) 41, (byte) -41};
    private static final byte[] S2 = new byte[]{(byte) -109, (byte) -39, (byte) -102, (byte) -75, (byte) -104, (byte) 34, (byte) 69, (byte) -4, (byte) -70, (byte) 106, (byte) -33, (byte) 2, (byte) -97, (byte) -36, (byte) 81, (byte) 89, (byte) 74, (byte) 23, (byte) 43, (byte) -62, (byte) -108, (byte) -12, (byte) -69, (byte) -93, (byte) 98, (byte) -28, (byte) 113, (byte) -44, (byte) -51, (byte) 112, (byte) 22, (byte) -31, (byte) 73, (byte) 60, (byte) -64, (byte) -40, (byte) 92, (byte) -101, (byte) -83, (byte) -123, TarConstants.LF_GNUTYPE_SPARSE, (byte) -95, (byte) 122, (byte) -56, Framer.STDIN_FRAME_PREFIX, (byte) -32, (byte) -47, (byte) 114, (byte) -90, (byte) 44, (byte) -60, (byte) -29, (byte) 118, (byte) 120, (byte) -73, (byte) -76, (byte) 9, HttpTokens.SEMI_COLON, (byte) 14, (byte) 65, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -34, (byte) -78, (byte) -112, (byte) 37, (byte) -91, (byte) -41, (byte) 3, (byte) 17, (byte) 0, (byte) -61, (byte) 46, (byte) -110, (byte) -17, (byte) 78, (byte) 18, (byte) -99, (byte) 125, (byte) -53, TarConstants.LF_DIR, Tnaf.POW_2_WIDTH, (byte) -43, (byte) 79, (byte) -98, (byte) 77, (byte) -87, (byte) 85, (byte) -58, (byte) -48, (byte) 123, (byte) 24, (byte) -105, (byte) -45, TarConstants.LF_FIFO, (byte) -26, (byte) 72, (byte) 86, (byte) -127, (byte) -113, (byte) 119, (byte) -52, (byte) -100, (byte) -71, (byte) -30, (byte) -84, (byte) -72, (byte) 47, (byte) 21, (byte) -92, (byte) 124, (byte) -38, (byte) 56, (byte) 30, (byte) 11, (byte) 5, (byte) -42, (byte) 20, (byte) 110, (byte) 108, (byte) 126, (byte) 102, (byte) -3, (byte) -79, (byte) -27, (byte) 96, (byte) -81, (byte) 94, TarConstants.LF_CHR, (byte) -121, (byte) -55, (byte) -16, (byte) 93, (byte) 109, Utf8.REPLACEMENT_BYTE, (byte) -120, (byte) -115, (byte) -57, (byte) -9, (byte) 29, (byte) -23, (byte) -20, (byte) -19, ByteCompanionObject.MIN_VALUE, (byte) 41, (byte) 39, (byte) -49, (byte) -103, (byte) -88, (byte) 80, (byte) 15, TarConstants.LF_CONTIG, (byte) 36, (byte) 40, TarConstants.LF_NORMAL, (byte) -107, (byte) -46, (byte) 62, (byte) 91, (byte) 64, (byte) -125, (byte) -77, (byte) 105, (byte) 87, (byte) 31, (byte) 7, (byte) 28, (byte) -118, PSSSigner.TRAILER_IMPLICIT, HttpTokens.SPACE, (byte) -21, (byte) -50, (byte) -114, (byte) -85, (byte) -18, (byte) 49, (byte) -94, (byte) 115, (byte) -7, (byte) -54, HttpTokens.COLON, (byte) 26, (byte) -5, HttpTokens.CARRIAGE_RETURN, (byte) -63, (byte) -2, (byte) -6, (byte) -14, (byte) 111, (byte) -67, (byte) -106, (byte) -35, (byte) 67, (byte) 82, (byte) -74, (byte) 8, (byte) -13, (byte) -82, (byte) -66, (byte) 25, (byte) -119, (byte) 50, (byte) 38, (byte) -80, (byte) -22, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 100, (byte) -124, (byte) -126, (byte) 107, (byte) -11, (byte) 121, (byte) -65, (byte) 1, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 117, (byte) 99, (byte) 27, (byte) 35, (byte) 61, (byte) 104, (byte) 42, (byte) 101, (byte) -24, (byte) -111, (byte) -10, (byte) -1, (byte) 19, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -15, (byte) 71, (byte) 10, ByteCompanionObject.MAX_VALUE, (byte) -59, (byte) -89, (byte) -25, (byte) 97, (byte) 90, (byte) 6, (byte) 70, (byte) 68, (byte) 66, (byte) 4, (byte) -96, (byte) -37, (byte) 57, (byte) -122, (byte) 84, (byte) -86, (byte) -116, TarConstants.LF_BLK, Framer.ENTER_FRAME_PREFIX, (byte) -117, (byte) -8, (byte) 12, (byte) 116, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER};
    private static final byte[] S3 = new byte[]{(byte) 104, (byte) -115, (byte) -54, (byte) 77, (byte) 115, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 78, (byte) 42, (byte) -44, (byte) 82, (byte) 38, (byte) -77, (byte) 84, (byte) 30, (byte) 25, (byte) 31, (byte) 34, (byte) 3, (byte) 70, (byte) 61, Framer.STDIN_FRAME_PREFIX, (byte) 74, TarConstants.LF_GNUTYPE_SPARSE, (byte) -125, (byte) 19, (byte) -118, (byte) -73, (byte) -43, (byte) 37, (byte) 121, (byte) -11, (byte) -67, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 47, HttpTokens.CARRIAGE_RETURN, (byte) 2, (byte) -19, (byte) 81, (byte) -98, (byte) 17, (byte) -14, (byte) 62, (byte) 85, (byte) 94, (byte) -47, (byte) 22, (byte) 60, (byte) 102, (byte) 112, (byte) 93, (byte) -13, (byte) 69, (byte) 64, (byte) -52, (byte) -24, (byte) -108, (byte) 86, (byte) 8, (byte) -50, (byte) 26, HttpTokens.COLON, (byte) -46, (byte) -31, (byte) -33, (byte) -75, (byte) 56, (byte) 110, (byte) 14, (byte) -27, (byte) -12, (byte) -7, (byte) -122, (byte) -23, (byte) 79, (byte) -42, (byte) -123, (byte) 35, (byte) -49, (byte) 50, (byte) -103, (byte) 49, (byte) 20, (byte) -82, (byte) -18, (byte) -56, (byte) 72, (byte) -45, TarConstants.LF_NORMAL, (byte) -95, (byte) -110, (byte) 65, (byte) -79, (byte) 24, (byte) -60, (byte) 44, (byte) 113, (byte) 114, (byte) 68, (byte) 21, (byte) -3, TarConstants.LF_CONTIG, (byte) -66, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -86, (byte) -101, (byte) -120, (byte) -40, (byte) -85, (byte) -119, (byte) -100, (byte) -6, (byte) 96, (byte) -22, PSSSigner.TRAILER_IMPLICIT, (byte) 98, (byte) 12, (byte) 36, (byte) -90, (byte) -88, (byte) -20, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, HttpTokens.SPACE, (byte) -37, (byte) 124, (byte) 40, (byte) -35, (byte) -84, (byte) 91, TarConstants.LF_BLK, (byte) 126, Tnaf.POW_2_WIDTH, (byte) -15, (byte) 123, (byte) -113, (byte) 99, (byte) -96, (byte) 5, (byte) -102, (byte) 67, (byte) 119, Framer.ENTER_FRAME_PREFIX, (byte) -65, (byte) 39, (byte) 9, (byte) -61, (byte) -97, (byte) -74, (byte) -41, (byte) 41, (byte) -62, (byte) -21, (byte) -64, (byte) -92, (byte) -117, (byte) -116, (byte) 29, (byte) -5, (byte) -1, (byte) -63, (byte) -78, (byte) -105, (byte) 46, (byte) -8, (byte) 101, (byte) -10, (byte) 117, (byte) 7, (byte) 4, (byte) 73, TarConstants.LF_CHR, (byte) -28, (byte) -39, (byte) -71, (byte) -48, (byte) 66, (byte) -57, (byte) 108, (byte) -112, (byte) 0, (byte) -114, (byte) 111, (byte) 80, (byte) 1, (byte) -59, (byte) -38, (byte) 71, Utf8.REPLACEMENT_BYTE, (byte) -51, (byte) 105, (byte) -94, (byte) -30, (byte) 122, (byte) -89, (byte) -58, (byte) -109, (byte) 15, (byte) 10, (byte) 6, (byte) -26, (byte) 43, (byte) -106, (byte) -93, (byte) 28, (byte) -81, (byte) 106, (byte) 18, (byte) -124, (byte) 57, (byte) -25, (byte) -80, (byte) -126, (byte) -9, (byte) -2, (byte) -99, (byte) -121, (byte) 92, (byte) -127, TarConstants.LF_DIR, (byte) -34, (byte) -76, (byte) -91, (byte) -4, ByteCompanionObject.MIN_VALUE, (byte) -17, (byte) -53, (byte) -69, (byte) 107, (byte) 118, (byte) -70, (byte) 90, (byte) 125, (byte) 120, (byte) 11, (byte) -107, (byte) -29, (byte) -83, (byte) 116, (byte) -104, HttpTokens.SEMI_COLON, TarConstants.LF_FIFO, (byte) 100, (byte) 109, (byte) -36, (byte) -16, (byte) 89, (byte) -87, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 23, ByteCompanionObject.MAX_VALUE, (byte) -111, (byte) -72, (byte) -55, (byte) 87, (byte) 27, (byte) -32, (byte) 97};
    private static final byte[] T0 = new byte[]{(byte) -92, (byte) -94, (byte) -87, (byte) -59, (byte) 78, (byte) -55, (byte) 3, (byte) -39, (byte) 126, (byte) 15, (byte) -46, (byte) -83, (byte) -25, (byte) -45, (byte) 39, (byte) 91, (byte) -29, (byte) -95, (byte) -24, (byte) -26, (byte) 124, (byte) 42, (byte) 85, (byte) 12, (byte) -122, (byte) 57, (byte) -41, (byte) -115, (byte) -72, (byte) 18, (byte) 111, (byte) 40, (byte) -51, (byte) -118, (byte) 112, (byte) 86, (byte) 114, (byte) -7, (byte) -65, (byte) 79, (byte) 115, (byte) -23, (byte) -9, (byte) 87, (byte) 22, (byte) -84, (byte) 80, (byte) -64, (byte) -99, (byte) -73, (byte) 71, (byte) 113, (byte) 96, (byte) -60, (byte) 116, (byte) 67, (byte) 108, (byte) 31, (byte) -109, (byte) 119, (byte) -36, (byte) -50, HttpTokens.SPACE, (byte) -116, (byte) -103, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 68, (byte) 1, (byte) -11, (byte) 30, (byte) -121, (byte) 94, (byte) 97, (byte) 44, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 29, (byte) -127, (byte) 21, (byte) -12, (byte) 35, (byte) -42, (byte) -22, (byte) -31, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -15, ByteCompanionObject.MAX_VALUE, (byte) -2, (byte) -38, (byte) 60, (byte) 7, TarConstants.LF_GNUTYPE_SPARSE, (byte) 106, (byte) -124, (byte) -100, (byte) -53, (byte) 2, (byte) -125, TarConstants.LF_CHR, (byte) -35, TarConstants.LF_DIR, (byte) -30, (byte) 89, (byte) 90, (byte) -104, (byte) -91, (byte) -110, (byte) 100, (byte) 4, (byte) 6, Tnaf.POW_2_WIDTH, (byte) 77, (byte) 28, (byte) -105, (byte) 8, (byte) 49, (byte) -18, (byte) -85, (byte) 5, (byte) -81, (byte) 121, (byte) -96, (byte) 24, (byte) 70, (byte) 109, (byte) -4, (byte) -119, (byte) -44, (byte) -57, (byte) -1, (byte) -16, (byte) -49, (byte) 66, (byte) -111, (byte) -8, (byte) 104, (byte) 10, (byte) 101, (byte) -114, (byte) -74, (byte) -3, (byte) -61, (byte) -17, (byte) 120, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -52, (byte) -98, TarConstants.LF_NORMAL, (byte) 46, PSSSigner.TRAILER_IMPLICIT, (byte) 11, (byte) 84, (byte) 26, (byte) -90, (byte) -69, (byte) 38, ByteCompanionObject.MIN_VALUE, (byte) 72, (byte) -108, (byte) 50, (byte) 125, (byte) -89, Utf8.REPLACEMENT_BYTE, (byte) -82, (byte) 34, (byte) 61, (byte) 102, (byte) -86, (byte) -10, (byte) 0, (byte) 93, (byte) -67, (byte) 74, (byte) -32, HttpTokens.SEMI_COLON, (byte) -76, (byte) 23, (byte) -117, (byte) -97, (byte) 118, (byte) -80, (byte) 36, (byte) -102, (byte) 37, (byte) 99, (byte) -37, (byte) -21, (byte) 122, (byte) 62, (byte) 92, (byte) -77, (byte) -79, (byte) 41, (byte) -14, (byte) -54, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 110, (byte) -40, (byte) -88, (byte) 47, (byte) 117, (byte) -33, (byte) 20, (byte) -5, (byte) 19, (byte) 73, (byte) -120, (byte) -78, (byte) -20, (byte) -28, TarConstants.LF_BLK, Framer.STDIN_FRAME_PREFIX, (byte) -106, (byte) -58, HttpTokens.COLON, (byte) -19, (byte) -107, (byte) 14, (byte) -27, (byte) -123, (byte) 107, (byte) 64, Framer.ENTER_FRAME_PREFIX, (byte) -101, (byte) 9, (byte) 25, (byte) 43, (byte) 82, (byte) -34, (byte) 69, (byte) -93, (byte) -6, (byte) 81, (byte) -62, (byte) -75, (byte) -47, (byte) -112, (byte) -71, (byte) -13, TarConstants.LF_CONTIG, (byte) -63, HttpTokens.CARRIAGE_RETURN, (byte) -70, (byte) 65, (byte) 17, (byte) 56, (byte) 123, (byte) -66, (byte) -48, (byte) -43, (byte) 105, TarConstants.LF_FIFO, (byte) -56, (byte) 98, (byte) 27, (byte) -126, (byte) -113};
    private static final byte[] T1 = new byte[]{(byte) -125, (byte) -14, (byte) 42, (byte) -21, (byte) -23, (byte) -65, (byte) 123, (byte) -100, TarConstants.LF_BLK, (byte) -106, (byte) -115, (byte) -104, (byte) -71, (byte) 105, (byte) -116, (byte) 41, (byte) 61, (byte) -120, (byte) 104, (byte) 6, (byte) 57, (byte) 17, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 14, (byte) -96, (byte) 86, (byte) 64, (byte) -110, (byte) 21, PSSSigner.TRAILER_IMPLICIT, (byte) -77, (byte) -36, (byte) 111, (byte) -8, (byte) 38, (byte) -70, (byte) -66, (byte) -67, (byte) 49, (byte) -5, (byte) -61, (byte) -2, ByteCompanionObject.MIN_VALUE, (byte) 97, (byte) -31, (byte) 122, (byte) 50, (byte) -46, (byte) 112, HttpTokens.SPACE, (byte) -95, (byte) 69, (byte) -20, (byte) -39, (byte) 26, (byte) 93, (byte) -76, (byte) -40, (byte) 9, (byte) -91, (byte) 85, (byte) -114, TarConstants.LF_CONTIG, (byte) 118, (byte) -87, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, Tnaf.POW_2_WIDTH, (byte) 23, TarConstants.LF_FIFO, (byte) 101, (byte) -79, (byte) -107, (byte) 98, (byte) 89, (byte) 116, (byte) -93, (byte) 80, (byte) 47, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -56, (byte) -48, (byte) -113, (byte) -51, (byte) -44, (byte) 60, (byte) -122, (byte) 18, (byte) 29, (byte) 35, (byte) -17, (byte) -12, TarConstants.LF_GNUTYPE_SPARSE, (byte) 25, TarConstants.LF_DIR, (byte) -26, ByteCompanionObject.MAX_VALUE, (byte) 94, (byte) -42, (byte) 121, (byte) 81, (byte) 34, (byte) 20, (byte) -9, (byte) 30, (byte) 74, (byte) 66, (byte) -101, (byte) 65, (byte) 115, Framer.STDIN_FRAME_PREFIX, (byte) -63, (byte) 92, (byte) -90, (byte) -94, (byte) -32, (byte) 46, (byte) -45, (byte) 40, (byte) -69, (byte) -55, (byte) -82, (byte) 106, (byte) -47, (byte) 90, TarConstants.LF_NORMAL, (byte) -112, (byte) -124, (byte) -7, (byte) -78, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -49, (byte) 126, (byte) -59, (byte) -53, (byte) -105, (byte) -28, (byte) 22, (byte) 108, (byte) -6, (byte) -80, (byte) 109, (byte) 31, (byte) 82, (byte) -103, HttpTokens.CARRIAGE_RETURN, (byte) 78, (byte) 3, (byte) -111, (byte) -62, (byte) 77, (byte) 100, (byte) 119, (byte) -97, (byte) -35, (byte) -60, (byte) 73, (byte) -118, (byte) -102, (byte) 36, (byte) 56, (byte) -89, (byte) 87, (byte) -123, (byte) -57, (byte) 124, (byte) 125, (byte) -25, (byte) -10, (byte) -73, (byte) -84, (byte) 39, (byte) 70, (byte) -34, (byte) -33, HttpTokens.SEMI_COLON, (byte) -41, (byte) -98, (byte) 43, (byte) 11, (byte) -43, (byte) 19, (byte) 117, (byte) -16, (byte) 114, (byte) -74, (byte) -99, (byte) 27, (byte) 1, Utf8.REPLACEMENT_BYTE, (byte) 68, (byte) -27, (byte) -121, (byte) -3, (byte) 7, (byte) -15, (byte) -85, (byte) -108, (byte) 24, (byte) -22, (byte) -4, HttpTokens.COLON, (byte) -126, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 5, (byte) 84, (byte) -37, (byte) 0, (byte) -117, (byte) -29, (byte) 72, (byte) 12, (byte) -54, (byte) 120, (byte) -119, (byte) 10, (byte) -1, (byte) 62, (byte) 91, (byte) -127, (byte) -18, (byte) 113, (byte) -30, (byte) -38, (byte) 44, (byte) -72, (byte) -75, (byte) -52, (byte) 110, (byte) -88, (byte) 107, (byte) -83, (byte) 96, (byte) -58, (byte) 8, (byte) 4, (byte) 2, (byte) -24, (byte) -11, (byte) 79, (byte) -92, (byte) -13, (byte) -64, (byte) -50, (byte) 67, (byte) 37, (byte) 28, Framer.ENTER_FRAME_PREFIX, TarConstants.LF_CHR, (byte) 15, (byte) -81, (byte) 71, (byte) -19, (byte) 102, (byte) 99, (byte) -109, (byte) -86};
    private static final byte[] T2 = new byte[]{(byte) 69, (byte) -44, (byte) 11, (byte) 67, (byte) -15, (byte) 114, (byte) -19, (byte) -92, (byte) -62, (byte) 56, (byte) -26, (byte) 113, (byte) -3, (byte) -74, HttpTokens.COLON, (byte) -107, (byte) 80, (byte) 68, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -30, (byte) 116, (byte) 107, (byte) 30, (byte) 17, (byte) 90, (byte) -58, (byte) -76, (byte) -40, (byte) -91, (byte) -118, (byte) 112, (byte) -93, (byte) -88, (byte) -6, (byte) 5, (byte) -39, (byte) -105, (byte) 64, (byte) -55, (byte) -112, (byte) -104, (byte) -113, (byte) -36, (byte) 18, (byte) 49, (byte) 44, (byte) 71, (byte) 106, (byte) -103, (byte) -82, (byte) -56, ByteCompanionObject.MAX_VALUE, (byte) -7, (byte) 79, (byte) 93, (byte) -106, (byte) 111, (byte) -12, (byte) -77, (byte) 57, Framer.ENTER_FRAME_PREFIX, (byte) -38, (byte) -100, (byte) -123, (byte) -98, HttpTokens.SEMI_COLON, (byte) -16, (byte) -65, (byte) -17, (byte) 6, (byte) -18, (byte) -27, Framer.STDIN_REQUEST_FRAME_PREFIX, HttpTokens.SPACE, Tnaf.POW_2_WIDTH, (byte) -52, (byte) 60, (byte) 84, (byte) 74, (byte) 82, (byte) -108, (byte) 14, (byte) -64, (byte) 40, (byte) -10, (byte) 86, (byte) 96, (byte) -94, (byte) -29, (byte) 15, (byte) -20, (byte) -99, (byte) 36, (byte) -125, (byte) 126, (byte) -43, (byte) 124, (byte) -21, (byte) 24, (byte) -41, (byte) -51, (byte) -35, (byte) 120, (byte) -1, (byte) -37, (byte) -95, (byte) 9, (byte) -48, (byte) 118, (byte) -124, (byte) 117, (byte) -69, (byte) 29, (byte) 26, (byte) 47, (byte) -80, (byte) -2, (byte) -42, TarConstants.LF_BLK, (byte) 99, TarConstants.LF_DIR, (byte) -46, (byte) 42, (byte) 89, (byte) 109, (byte) 77, (byte) 119, (byte) -25, (byte) -114, (byte) 97, (byte) -49, (byte) -97, (byte) -50, (byte) 39, (byte) -11, ByteCompanionObject.MIN_VALUE, (byte) -122, (byte) -57, (byte) -90, (byte) -5, (byte) -8, (byte) -121, (byte) -85, (byte) 98, Utf8.REPLACEMENT_BYTE, (byte) -33, (byte) 72, (byte) 0, (byte) 20, (byte) -102, (byte) -67, (byte) 91, (byte) 4, (byte) -110, (byte) 2, (byte) 37, (byte) 101, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_GNUTYPE_SPARSE, (byte) 12, (byte) -14, (byte) 41, (byte) -81, (byte) 23, (byte) 108, (byte) 65, TarConstants.LF_NORMAL, (byte) -23, (byte) -109, (byte) 85, (byte) -9, (byte) -84, (byte) 104, (byte) 38, (byte) -60, (byte) 125, (byte) -54, (byte) 122, (byte) 62, (byte) -96, TarConstants.LF_CONTIG, (byte) 3, (byte) -63, TarConstants.LF_FIFO, (byte) 105, (byte) 102, (byte) 8, (byte) 22, (byte) -89, PSSSigner.TRAILER_IMPLICIT, (byte) -59, (byte) -45, (byte) 34, (byte) -73, (byte) 19, (byte) 70, (byte) 50, (byte) -24, (byte) 87, (byte) -120, (byte) 43, (byte) -127, (byte) -78, (byte) 78, (byte) 100, (byte) 28, (byte) -86, (byte) -111, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 46, (byte) -101, (byte) 92, (byte) 27, (byte) 81, (byte) 115, (byte) 66, (byte) 35, (byte) 1, (byte) 110, (byte) -13, HttpTokens.CARRIAGE_RETURN, (byte) -66, (byte) 61, (byte) 10, Framer.STDIN_FRAME_PREFIX, (byte) 31, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, TarConstants.LF_CHR, (byte) 25, (byte) 123, (byte) 94, (byte) -22, (byte) -34, (byte) -117, (byte) -53, (byte) -87, (byte) -116, (byte) -115, (byte) -83, (byte) 73, (byte) -126, (byte) -28, (byte) -70, (byte) -61, (byte) 21, (byte) -47, (byte) -32, (byte) -119, (byte) -4, (byte) -79, (byte) -71, (byte) -75, (byte) 7, (byte) 121, (byte) -72, (byte) -31};
    private static final byte[] T3 = new byte[]{(byte) -78, (byte) -74, (byte) 35, (byte) 17, (byte) -89, (byte) -120, (byte) -59, (byte) -90, (byte) 57, (byte) -113, (byte) -60, (byte) -24, (byte) 115, (byte) 34, (byte) 67, (byte) -61, (byte) -126, (byte) 39, (byte) -51, (byte) 24, (byte) 81, (byte) 98, Framer.STDIN_FRAME_PREFIX, (byte) -9, (byte) 92, (byte) 14, HttpTokens.SEMI_COLON, (byte) -3, (byte) -54, (byte) -101, HttpTokens.CARRIAGE_RETURN, (byte) 15, (byte) 121, (byte) -116, Tnaf.POW_2_WIDTH, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 116, (byte) 28, (byte) 10, (byte) -114, (byte) 124, (byte) -108, (byte) 7, (byte) -57, (byte) 94, (byte) 20, (byte) -95, Framer.ENTER_FRAME_PREFIX, (byte) 87, (byte) 80, (byte) 78, (byte) -87, ByteCompanionObject.MIN_VALUE, (byte) -39, (byte) -17, (byte) 100, (byte) 65, (byte) -49, (byte) 60, (byte) -18, (byte) 46, (byte) 19, (byte) 41, (byte) -70, TarConstants.LF_BLK, (byte) 90, (byte) -82, (byte) -118, (byte) 97, TarConstants.LF_CHR, (byte) 18, (byte) -71, (byte) 85, (byte) -88, (byte) 21, (byte) 5, (byte) -10, (byte) 3, (byte) 6, (byte) 73, (byte) -75, (byte) 37, (byte) 9, (byte) 22, (byte) 12, (byte) 42, (byte) 56, (byte) -4, HttpTokens.SPACE, (byte) -12, (byte) -27, ByteCompanionObject.MAX_VALUE, (byte) -41, (byte) 49, (byte) 43, (byte) 102, (byte) 111, (byte) -1, (byte) 114, (byte) -122, (byte) -16, (byte) -93, (byte) 47, (byte) 120, (byte) 0, PSSSigner.TRAILER_IMPLICIT, (byte) -52, (byte) -30, (byte) -80, (byte) -15, (byte) 66, (byte) -76, TarConstants.LF_NORMAL, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 96, (byte) 4, (byte) -20, (byte) -91, (byte) -29, (byte) -117, (byte) -25, (byte) 29, (byte) -65, (byte) -124, (byte) 123, (byte) -26, (byte) -127, (byte) -8, (byte) -34, (byte) -40, (byte) -46, (byte) 23, (byte) -50, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 71, (byte) -42, (byte) 105, (byte) 108, (byte) 25, (byte) -103, (byte) -102, (byte) 1, (byte) -77, (byte) -123, (byte) -79, (byte) -7, (byte) 89, (byte) -62, TarConstants.LF_CONTIG, (byte) -23, (byte) -56, (byte) -96, (byte) -19, (byte) 79, (byte) -119, (byte) 104, (byte) 109, (byte) -43, (byte) 38, (byte) -111, (byte) -121, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -67, (byte) -55, (byte) -104, (byte) -36, (byte) 117, (byte) -64, (byte) 118, (byte) -11, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 107, (byte) 126, (byte) -21, (byte) 82, (byte) -53, (byte) -47, (byte) 91, (byte) -97, (byte) 11, (byte) -37, (byte) 64, (byte) -110, (byte) 26, (byte) -6, (byte) -84, (byte) -28, (byte) -31, (byte) 113, (byte) 31, (byte) 101, (byte) -115, (byte) -105, (byte) -98, (byte) -107, (byte) -112, (byte) 93, (byte) -73, (byte) -63, (byte) -81, (byte) 84, (byte) -5, (byte) 2, (byte) -32, TarConstants.LF_DIR, (byte) -69, HttpTokens.COLON, (byte) 77, (byte) -83, (byte) 44, (byte) 61, (byte) 86, (byte) 8, (byte) 27, (byte) 74, (byte) -109, (byte) 106, (byte) -85, (byte) -72, (byte) 122, (byte) -14, (byte) 125, (byte) -38, Utf8.REPLACEMENT_BYTE, (byte) -2, (byte) 62, (byte) -66, (byte) -22, (byte) -86, (byte) 68, (byte) -58, (byte) -48, TarConstants.LF_FIFO, (byte) 72, (byte) 112, (byte) -106, (byte) 119, (byte) 36, TarConstants.LF_GNUTYPE_SPARSE, (byte) -33, (byte) -13, (byte) -125, (byte) 40, (byte) 50, (byte) 69, (byte) 30, (byte) -92, (byte) -45, (byte) -94, (byte) 70, (byte) 110, (byte) -100, (byte) -35, (byte) 99, (byte) -44, (byte) -99};
    private boolean forEncryption;
    private long[] internalState;
    private long[][] roundKeys;
    private int roundsAmount;
    private int wordsInBlock;
    private int wordsInKey;
    private long[] workingKey;

    public DSTU7624Engine(int i) throws IllegalArgumentException {
        if (!(i == 128 || i == 256)) {
            if (i != 512) {
                throw new IllegalArgumentException("unsupported block length: only 128/256/512 are allowed");
            }
        }
        this.wordsInBlock = i >>> 6;
        this.internalState = new long[this.wordsInBlock];
    }

    private void addRoundKey(int i) {
        long[] jArr = this.roundKeys[i];
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr2 = this.internalState;
            jArr2[i2] = jArr2[i2] + jArr[i2];
        }
    }

    private void decryptBlock_128(byte[] bArr, int i, byte[] bArr2, int i2) {
        byte[] bArr3 = bArr2;
        int i3 = i2;
        long littleEndianToLong = Pack.littleEndianToLong(bArr, i);
        long littleEndianToLong2 = Pack.littleEndianToLong(bArr, i + 8);
        long[][] jArr = this.roundKeys;
        int i4 = this.roundsAmount;
        long[] jArr2 = jArr[i4];
        littleEndianToLong -= jArr2[0];
        littleEndianToLong2 -= jArr2[1];
        while (true) {
            littleEndianToLong = mixColumnInv(littleEndianToLong);
            littleEndianToLong2 = mixColumnInv(littleEndianToLong2);
            int i5 = (int) littleEndianToLong;
            int i6 = (int) (littleEndianToLong >>> 32);
            int i7 = (int) littleEndianToLong2;
            int i8 = (int) (littleEndianToLong2 >>> 32);
            byte[] bArr4 = T0;
            byte b = bArr4[i5 & 255];
            byte[] bArr5 = T1;
            byte b2 = bArr5[(i5 >>> 8) & 255];
            byte[] bArr6 = T2;
            byte b3 = bArr6[(i5 >>> 16) & 255];
            byte[] bArr7 = T3;
            i5 = bArr7[i5 >>> 24] << 24;
            i5 |= ((b3 & 255) << 16) | ((b & 255) | ((b2 & 255) << 8));
            b3 = bArr4[i8 & 255];
            b = bArr5[(i8 >>> 8) & 255];
            b2 = bArr6[(i8 >>> 16) & 255];
            long j = (((long) ((bArr7[i8 >>> 24] << 24) | (((b3 & 255) | ((b & 255) << 8)) | ((b2 & 255) << 16)))) << 32) | (((long) i5) & BodyPartID.bodyIdMax);
            byte b4 = bArr4[i7 & 255];
            b3 = bArr5[(i7 >>> 8) & 255];
            b = bArr6[(i7 >>> 16) & 255];
            i7 = (bArr7[i7 >>> 24] << 24) | (((b4 & 255) | ((b3 & 255) << 8)) | ((b & 255) << 16));
            byte b5 = bArr4[i6 & 255];
            b4 = bArr5[(i6 >>> 8) & 255];
            b3 = bArr6[(i6 >>> 16) & 255];
            littleEndianToLong = (((long) ((bArr7[i6 >>> 24] << 24) | (((b5 & 255) | ((b4 & 255) << 8)) | ((b3 & 255) << 16)))) << 32) | (((long) i7) & BodyPartID.bodyIdMax);
            i4--;
            if (i4 == 0) {
                long[] jArr3 = r0.roundKeys[0];
                littleEndianToLong -= jArr3[1];
                Pack.longToLittleEndian(j - jArr3[0], bArr3, i3);
                Pack.longToLittleEndian(littleEndianToLong, bArr3, i3 + 8);
                return;
            }
            jArr3 = r0.roundKeys[i4];
            long j2 = littleEndianToLong ^ jArr3[1];
            littleEndianToLong = j ^ jArr3[0];
            littleEndianToLong2 = j2;
        }
    }

    private void encryptBlock_128(byte[] bArr, int i, byte[] bArr2, int i2) {
        byte[] bArr3 = bArr2;
        int i3 = i2;
        long littleEndianToLong = Pack.littleEndianToLong(bArr, i);
        long littleEndianToLong2 = Pack.littleEndianToLong(bArr, i + 8);
        long[] jArr = this.roundKeys[0];
        littleEndianToLong += jArr[0];
        littleEndianToLong2 += jArr[1];
        int i4 = 0;
        while (true) {
            int i5 = (int) littleEndianToLong;
            int i6 = (int) (littleEndianToLong >>> 32);
            int i7 = (int) littleEndianToLong2;
            int i8 = (int) (littleEndianToLong2 >>> 32);
            byte[] bArr4 = S0;
            byte b = bArr4[i5 & 255];
            byte[] bArr5 = S1;
            byte b2 = bArr5[(i5 >>> 8) & 255];
            byte[] bArr6 = S2;
            byte b3 = bArr6[(i5 >>> 16) & 255];
            byte[] bArr7 = S3;
            int i9 = (((b3 & 255) << 16) | ((b & 255) | ((b2 & 255) << 8))) | (bArr7[i5 >>> 24] << 24);
            byte b4 = bArr4[i8 & 255];
            b = bArr5[(i8 >>> 8) & 255];
            b2 = bArr6[(i8 >>> 16) & 255];
            long j = (((long) ((bArr7[i8 >>> 24] << 24) | (((b4 & 255) | ((b & 255) << 8)) | ((b2 & 255) << 16)))) << 32) | (((long) i9) & BodyPartID.bodyIdMax);
            byte b5 = bArr4[i7 & 255];
            b3 = bArr5[(i7 >>> 8) & 255];
            byte b6 = bArr6[(i7 >>> 16) & 255];
            i7 = (bArr7[i7 >>> 24] << 24) | (((b5 & 255) | ((b3 & 255) << 8)) | ((b6 & 255) << 16));
            byte b7 = bArr4[i6 & 255];
            b5 = bArr5[(i6 >>> 8) & 255];
            b3 = bArr6[(i6 >>> 16) & 255];
            littleEndianToLong = (((long) ((bArr7[i6 >>> 24] << 24) | (((b7 & 255) | ((b5 & 255) << 8)) | ((b3 & 255) << 16)))) << 32) | (((long) i7) & BodyPartID.bodyIdMax);
            j = mixColumn(j);
            littleEndianToLong = mixColumn(littleEndianToLong);
            i4++;
            i8 = r0.roundsAmount;
            if (i4 == i8) {
                long[] jArr2 = r0.roundKeys[i8];
                j += jArr2[0];
                littleEndianToLong += jArr2[1];
                byte[] bArr8 = bArr2;
                int i10 = i2;
                Pack.longToLittleEndian(j, bArr8, i10);
                Pack.longToLittleEndian(littleEndianToLong, bArr8, i10 + 8);
                return;
            }
            bArr8 = bArr2;
            i10 = i2;
            long[] jArr3 = r0.roundKeys[i4];
            long j2 = j ^ jArr3[0];
            bArr3 = bArr8;
            littleEndianToLong2 = littleEndianToLong ^ jArr3[1];
            i3 = i10;
            littleEndianToLong = j2;
        }
    }

    private void invShiftRows() {
        int i = this.wordsInBlock;
        long[] jArr;
        long j;
        long j2;
        if (i == 2) {
            jArr = r0.internalState;
            j = jArr[0];
            long j3 = jArr[1];
            j2 = -4294967296L & (j ^ j3);
            j ^= j2;
            j2 ^= j3;
            jArr[0] = j;
            jArr[1] = j2;
        } else if (i == 4) {
            jArr = r0.internalState;
            r13 = jArr[0];
            r15 = jArr[1];
            r17 = jArr[2];
            r19 = jArr[3];
            r21 = (r13 ^ r15) & -281470681808896L;
            r13 ^= r21;
            r15 ^= r21;
            r10 = (r17 ^ r19) & -281470681808896L;
            r17 ^= r10;
            r10 = r19 ^ r10;
            j2 = (r13 ^ r17) & -4294967296L;
            r13 ^= j2;
            j2 = r17 ^ j2;
            j = (r15 ^ r10) & 281474976645120L;
            r15 ^= j;
            j ^= r10;
            jArr[0] = r13;
            jArr[1] = r15;
            jArr[2] = j2;
            jArr[3] = j;
        } else if (i == 8) {
            jArr = r0.internalState;
            r13 = jArr[0];
            r15 = jArr[1];
            r17 = jArr[2];
            r19 = jArr[3];
            r21 = jArr[4];
            long j4 = jArr[5];
            long j5 = jArr[6];
            long j6 = jArr[7];
            long j7 = (r13 ^ r15) & -71777214294589696L;
            r13 ^= j7;
            r15 ^= j7;
            j7 = (r17 ^ r19) & -71777214294589696L;
            r17 ^= j7;
            r19 ^= j7;
            j7 = (r21 ^ j4) & -71777214294589696L;
            r21 ^= j7;
            j4 ^= j7;
            j7 = (j5 ^ j6) & -71777214294589696L;
            j5 ^= j7;
            j6 ^= j7;
            j7 = (r13 ^ r17) & -281470681808896L;
            r13 ^= j7;
            r17 ^= j7;
            j7 = (r15 ^ r19) & 72056494543077120L;
            r15 ^= j7;
            r19 ^= j7;
            r10 = (r21 ^ j5) & -281470681808896L;
            r21 ^= r10;
            r10 = j5 ^ r10;
            j5 = (j4 ^ j6) & 72056494543077120L;
            j4 ^= j5;
            j5 = j6 ^ j5;
            j2 = (r13 ^ r21) & -4294967296L;
            r13 ^= j2;
            j2 = r21 ^ j2;
            r21 = (r15 ^ j4) & 72057594021150720L;
            r15 ^= r21;
            r21 = j4 ^ r21;
            j = (r17 ^ r10) & 281474976645120L;
            r17 ^= j;
            j ^= r10;
            r10 = (r19 ^ j5) & 1099511627520L;
            r19 ^= r10;
            r10 = j5 ^ r10;
            jArr[0] = r13;
            jArr[1] = r15;
            jArr[2] = r17;
            jArr[3] = r19;
            jArr[4] = j2;
            jArr[5] = r21;
            jArr[6] = j;
            jArr[7] = r10;
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void invSubBytes() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            long j = jArr[i];
            int i2 = (int) j;
            int i3 = (int) (j >>> 32);
            byte[] bArr = T0;
            byte b = bArr[i2 & 255];
            byte[] bArr2 = T1;
            byte b2 = bArr2[(i2 >>> 8) & 255];
            byte[] bArr3 = T2;
            byte b3 = bArr3[(i2 >>> 16) & 255];
            byte[] bArr4 = T3;
            jArr[i] = (((long) ((bArr4[i2 >>> 24] << 24) | (((b & 255) | ((b2 & 255) << 8)) | ((b3 & 255) << 16)))) & BodyPartID.bodyIdMax) | (((long) ((((bArr[i3 & 255] & 255) | ((bArr2[(i3 >>> 8) & 255] & 255) << 8)) | ((bArr3[(i3 >>> 16) & 255] & 255) << 16)) | (bArr4[i3 >>> 24] << 24))) << 32);
        }
    }

    private static long mixColumn(long j) {
        long mulX = mulX(j);
        long rotate = rotate(8, j) ^ j;
        rotate = (rotate ^ rotate(16, rotate)) ^ rotate(48, j);
        return ((rotate(32, mulX2((j ^ rotate) ^ mulX)) ^ rotate) ^ rotate(40, mulX)) ^ rotate(48, mulX);
    }

    private static long mixColumnInv(long j) {
        long j2 = j;
        long rotate = rotate(8, j2) ^ j2;
        rotate = (rotate ^ rotate(32, rotate)) ^ rotate(48, j2);
        long j3 = rotate ^ j2;
        long rotate2 = rotate(48, j2);
        long rotate3 = rotate(56, j2);
        long j4 = j3 ^ rotate3;
        j4 = mulX(j4) ^ rotate(56, j3);
        j4 = rotate(40, mulX(j4) ^ j2) ^ (rotate(16, j3) ^ j2);
        j4 = mulX(j4) ^ (j3 ^ rotate2);
        return mulX(rotate(40, ((j2 ^ rotate(32, j3)) ^ rotate3) ^ mulX(((rotate2 ^ (rotate(24, j2) ^ j3)) ^ rotate3) ^ mulX(mulX(j4) ^ rotate(16, rotate))))) ^ rotate;
    }

    private void mixColumns() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            jArr[i] = mixColumn(jArr[i]);
        }
    }

    private void mixColumnsInv() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            jArr[i] = mixColumnInv(jArr[i]);
        }
    }

    private static long mulX(long j) {
        return (((j & -9187201950435737472L) >>> 7) * 29) ^ ((9187201950435737471L & j) << 1);
    }

    private static long mulX2(long j) {
        return (((j & 4629771061636907072L) >>> 6) * 29) ^ (((4557430888798830399L & j) << 2) ^ (((-9187201950435737472L & j) >>> 6) * 29));
    }

    private static long rotate(int i, long j) {
        return (j << (-i)) | (j >>> i);
    }

    private void rotateLeft(long[] jArr, long[] jArr2) {
        int i = this.wordsInBlock;
        if (i == 2) {
            long j = jArr[0];
            long j2 = jArr[1];
            jArr2[0] = (j >>> 56) | (j2 << 8);
            jArr2[1] = (j << 8) | (j2 >>> 56);
        } else if (i == 4) {
            r1 = jArr[0];
            r10 = jArr[1];
            r12 = jArr[2];
            r14 = jArr[3];
            jArr2[0] = (r10 >>> 24) | (r12 << 40);
            jArr2[1] = (r12 >>> 24) | (r14 << 40);
            jArr2[2] = (r14 >>> 24) | (r1 << 40);
            jArr2[3] = (r1 >>> 24) | (r10 << 40);
        } else if (i == 8) {
            r1 = jArr[0];
            r10 = jArr[1];
            r12 = jArr[2];
            r14 = jArr[3];
            long j3 = jArr[4];
            long j4 = jArr[5];
            long j5 = jArr[6];
            long j6 = jArr[7];
            jArr2[0] = (r12 >>> 24) | (r14 << 40);
            jArr2[1] = (r14 >>> 24) | (j3 << 40);
            jArr2[2] = (j3 >>> 24) | (j4 << 40);
            jArr2[3] = (j4 >>> 24) | (j5 << 40);
            jArr2[4] = (j5 >>> 24) | (j6 << 40);
            jArr2[5] = (j6 >>> 24) | (r1 << 40);
            jArr2[6] = (r1 >>> 24) | (r10 << 40);
            jArr2[7] = (r10 >>> 24) | (r12 << 40);
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void shiftRows() {
        int i = this.wordsInBlock;
        long[] jArr;
        long j;
        long j2;
        if (i == 2) {
            jArr = r0.internalState;
            j = jArr[0];
            long j3 = jArr[1];
            j2 = -4294967296L & (j ^ j3);
            j ^= j2;
            j2 ^= j3;
            jArr[0] = j;
            jArr[1] = j2;
        } else if (i == 4) {
            jArr = r0.internalState;
            r13 = jArr[0];
            r15 = jArr[1];
            r17 = jArr[2];
            r19 = jArr[3];
            j2 = (r13 ^ r17) & -4294967296L;
            r13 ^= j2;
            j2 = r17 ^ j2;
            j = (r15 ^ r19) & 281474976645120L;
            r15 ^= j;
            j = r19 ^ j;
            r17 = (r13 ^ r15) & -281470681808896L;
            r15 ^= r17;
            r10 = (j2 ^ j) & -281470681808896L;
            j2 ^= r10;
            j ^= r10;
            jArr[0] = r13 ^ r17;
            jArr[1] = r15;
            jArr[2] = j2;
            jArr[3] = j;
        } else if (i == 8) {
            jArr = r0.internalState;
            r13 = jArr[0];
            r15 = jArr[1];
            r17 = jArr[2];
            r19 = jArr[3];
            long j4 = jArr[4];
            long j5 = jArr[5];
            long j6 = jArr[6];
            long j7 = jArr[7];
            j2 = (r13 ^ j4) & -4294967296L;
            r13 ^= j2;
            j2 = j4 ^ j2;
            j4 = (r15 ^ j5) & 72057594021150720L;
            r15 ^= j4;
            j4 = j5 ^ j4;
            j = (r17 ^ j6) & 281474976645120L;
            r17 ^= j;
            j = j6 ^ j;
            j5 = (r19 ^ j7) & 1099511627520L;
            r19 ^= j5;
            j5 = j7 ^ j5;
            j6 = (r13 ^ r17) & -281470681808896L;
            r13 ^= j6;
            r17 ^= j6;
            j6 = (r15 ^ r19) & 72056494543077120L;
            r15 ^= j6;
            r19 ^= j6;
            r10 = (j2 ^ j) & -281470681808896L;
            j2 ^= r10;
            j ^= r10;
            r10 = (j4 ^ j5) & 72056494543077120L;
            j4 ^= r10;
            r10 = j5 ^ r10;
            j5 = (r13 ^ r15) & -71777214294589696L;
            r13 ^= j5;
            r15 ^= j5;
            j5 = (r17 ^ r19) & -71777214294589696L;
            r17 ^= j5;
            r19 ^= j5;
            j5 = (j2 ^ j4) & -71777214294589696L;
            j2 ^= j5;
            j4 ^= j5;
            j5 = (j ^ r10) & -71777214294589696L;
            j ^= j5;
            r10 ^= j5;
            jArr[0] = r13;
            jArr[1] = r15;
            jArr[2] = r17;
            jArr[3] = r19;
            jArr[4] = j2;
            jArr[5] = j4;
            jArr[6] = j;
            jArr[7] = r10;
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void subBytes() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            long j = jArr[i];
            int i2 = (int) j;
            int i3 = (int) (j >>> 32);
            byte[] bArr = S0;
            byte b = bArr[i2 & 255];
            byte[] bArr2 = S1;
            byte b2 = bArr2[(i2 >>> 8) & 255];
            byte[] bArr3 = S2;
            byte b3 = bArr3[(i2 >>> 16) & 255];
            byte[] bArr4 = S3;
            jArr[i] = (((long) ((bArr4[i2 >>> 24] << 24) | (((b & 255) | ((b2 & 255) << 8)) | ((b3 & 255) << 16)))) & BodyPartID.bodyIdMax) | (((long) ((((bArr[i3 & 255] & 255) | ((bArr2[(i3 >>> 8) & 255] & 255) << 8)) | ((bArr3[(i3 >>> 16) & 255] & 255) << 16)) | (bArr4[i3 >>> 24] << 24))) << 32);
        }
    }

    private void subRoundKey(int i) {
        long[] jArr = this.roundKeys[i];
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr2 = this.internalState;
            jArr2[i2] = jArr2[i2] - jArr[i2];
        }
    }

    private void workingKeyExpandEven(long[] jArr, long[] jArr2) {
        int i = this.wordsInKey;
        Object obj = new long[i];
        long[] jArr3 = new long[this.wordsInBlock];
        System.arraycopy(jArr, 0, obj, 0, i);
        long j = 281479271743489L;
        int i2 = 0;
        while (true) {
            int i3;
            for (i = 0; i < this.wordsInBlock; i++) {
                jArr3[i] = jArr2[i] + j;
            }
            for (i = 0; i < this.wordsInBlock; i++) {
                this.internalState[i] = obj[i] + jArr3[i];
            }
            subBytes();
            shiftRows();
            mixColumns();
            for (i = 0; i < this.wordsInBlock; i++) {
                long[] jArr4 = this.internalState;
                jArr4[i] = jArr4[i] ^ jArr3[i];
            }
            subBytes();
            shiftRows();
            mixColumns();
            i = 0;
            while (true) {
                i3 = this.wordsInBlock;
                if (i >= i3) {
                    break;
                }
                jArr4 = this.internalState;
                jArr4[i] = jArr4[i] + jArr3[i];
                i++;
            }
            System.arraycopy(this.internalState, 0, this.roundKeys[i2], 0, i3);
            if (this.roundsAmount != i2) {
                if (this.wordsInBlock != this.wordsInKey) {
                    i2 += 2;
                    j <<= 1;
                    for (i = 0; i < this.wordsInBlock; i++) {
                        jArr3[i] = jArr2[i] + j;
                    }
                    i = 0;
                    while (true) {
                        i3 = this.wordsInBlock;
                        if (i >= i3) {
                            break;
                        }
                        this.internalState[i] = obj[i3 + i] + jArr3[i];
                        i++;
                    }
                    subBytes();
                    shiftRows();
                    mixColumns();
                    for (i = 0; i < this.wordsInBlock; i++) {
                        jArr4 = this.internalState;
                        jArr4[i] = jArr4[i] ^ jArr3[i];
                    }
                    subBytes();
                    shiftRows();
                    mixColumns();
                    i = 0;
                    while (true) {
                        i3 = this.wordsInBlock;
                        if (i >= i3) {
                            break;
                        }
                        jArr4 = this.internalState;
                        jArr4[i] = jArr4[i] + jArr3[i];
                        i++;
                    }
                    System.arraycopy(this.internalState, 0, this.roundKeys[i2], 0, i3);
                    if (this.roundsAmount == i2) {
                        return;
                    }
                }
                i2 += 2;
                j <<= 1;
                long j2 = obj[0];
                for (i = 1; i < obj.length; i++) {
                    obj[i - 1] = obj[i];
                }
                obj[obj.length - 1] = j2;
            } else {
                return;
            }
        }
    }

    private void workingKeyExpandKT(long[] jArr, long[] jArr2) {
        int i = this.wordsInBlock;
        Object obj = new long[i];
        Object obj2 = new long[i];
        this.internalState = new long[i];
        long[] jArr3 = this.internalState;
        long j = jArr3[0];
        int i2 = this.wordsInKey;
        jArr3[0] = j + ((long) ((i + i2) + 1));
        if (i == i2) {
            System.arraycopy(jArr, 0, obj, 0, obj.length);
            System.arraycopy(jArr, 0, obj2, 0, obj2.length);
        } else {
            System.arraycopy(jArr, 0, obj, 0, i);
            i = this.wordsInBlock;
            System.arraycopy(jArr, i, obj2, 0, i);
        }
        int i3 = 0;
        while (true) {
            long[] jArr4 = this.internalState;
            if (i3 >= jArr4.length) {
                break;
            }
            jArr4[i3] = jArr4[i3] + obj[i3];
            i3++;
        }
        subBytes();
        shiftRows();
        mixColumns();
        i3 = 0;
        while (true) {
            jArr4 = this.internalState;
            if (i3 >= jArr4.length) {
                break;
            }
            jArr4[i3] = jArr4[i3] ^ obj2[i3];
            i3++;
        }
        subBytes();
        shiftRows();
        mixColumns();
        i3 = 0;
        while (true) {
            jArr4 = this.internalState;
            if (i3 < jArr4.length) {
                jArr4[i3] = jArr4[i3] + obj[i3];
                i3++;
            } else {
                subBytes();
                shiftRows();
                mixColumns();
                System.arraycopy(this.internalState, 0, jArr2, 0, this.wordsInBlock);
                return;
            }
        }
    }

    private void workingKeyExpandOdd() {
        for (int i = 1; i < this.roundsAmount; i += 2) {
            long[][] jArr = this.roundKeys;
            rotateLeft(jArr[i - 1], jArr[i]);
        }
    }

    private void xorRoundKey(int i) {
        long[] jArr = this.roundKeys[i];
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr2 = this.internalState;
            jArr2[i2] = jArr2[i2] ^ jArr[i2];
        }
    }

    public String getAlgorithmName() {
        return "DSTU7624";
    }

    public int getBlockSize() {
        return this.wordsInBlock << 3;
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof KeyParameter) {
            int i;
            long[][] jArr;
            long[] jArr2;
            this.forEncryption = z;
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            int length = key.length << 3;
            int i2 = this.wordsInBlock << 6;
            if (!(length == 128 || length == 256)) {
                if (length != 512) {
                    throw new IllegalArgumentException("unsupported key length: only 128/256/512 are allowed");
                }
            }
            if (length != i2) {
                if (length != i2 * 2) {
                    throw new IllegalArgumentException("Unsupported key length");
                }
            }
            if (length == 128) {
                i2 = 10;
            } else if (length == 256) {
                i2 = 14;
            } else if (length != 512) {
                this.wordsInKey = length >>> 6;
                this.roundKeys = new long[(this.roundsAmount + 1)][];
                i = 0;
                while (true) {
                    jArr = this.roundKeys;
                    if (i < jArr.length) {
                        break;
                    }
                    jArr[i] = new long[this.wordsInBlock];
                    i++;
                }
                this.workingKey = new long[this.wordsInKey];
                if (key.length != (length >>> 3)) {
                    Pack.littleEndianToLong(key, 0, this.workingKey);
                    jArr2 = new long[this.wordsInBlock];
                    workingKeyExpandKT(this.workingKey, jArr2);
                    workingKeyExpandEven(this.workingKey, jArr2);
                    workingKeyExpandOdd();
                    return;
                }
                throw new IllegalArgumentException("Invalid key parameter passed to DSTU7624Engine init");
            } else {
                i2 = 18;
            }
            this.roundsAmount = i2;
            this.wordsInKey = length >>> 6;
            this.roundKeys = new long[(this.roundsAmount + 1)][];
            i = 0;
            while (true) {
                jArr = this.roundKeys;
                if (i < jArr.length) {
                    break;
                }
                jArr[i] = new long[this.wordsInBlock];
                i++;
            }
            this.workingKey = new long[this.wordsInKey];
            if (key.length != (length >>> 3)) {
                throw new IllegalArgumentException("Invalid key parameter passed to DSTU7624Engine init");
            }
            Pack.littleEndianToLong(key, 0, this.workingKey);
            jArr2 = new long[this.wordsInBlock];
            workingKeyExpandKT(this.workingKey, jArr2);
            workingKeyExpandEven(this.workingKey, jArr2);
            workingKeyExpandOdd();
            return;
        }
        throw new IllegalArgumentException("Invalid parameter passed to DSTU7624Engine init");
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        if (this.workingKey == null) {
            throw new IllegalStateException("DSTU7624Engine not initialised");
        } else if (getBlockSize() + i > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        } else if (getBlockSize() + i2 <= bArr2.length) {
            int i3 = 0;
            int i4;
            if (this.forEncryption) {
                if (this.wordsInBlock != 2) {
                    Pack.littleEndianToLong(bArr, i, this.internalState);
                    addRoundKey(0);
                    while (true) {
                        subBytes();
                        shiftRows();
                        mixColumns();
                        i3++;
                        i4 = this.roundsAmount;
                        if (i3 == i4) {
                            break;
                        }
                        xorRoundKey(i3);
                    }
                    addRoundKey(i4);
                    Pack.longToLittleEndian(this.internalState, bArr2, i2);
                } else {
                    encryptBlock_128(bArr, i, bArr2, i2);
                }
            } else if (this.wordsInBlock != 2) {
                Pack.littleEndianToLong(bArr, i, this.internalState);
                subRoundKey(this.roundsAmount);
                i4 = this.roundsAmount;
                while (true) {
                    mixColumnsInv();
                    invShiftRows();
                    invSubBytes();
                    i4--;
                    if (i4 == 0) {
                        break;
                    }
                    xorRoundKey(i4);
                }
                subRoundKey(0);
                Pack.longToLittleEndian(this.internalState, bArr2, i2);
            } else {
                decryptBlock_128(bArr, i, bArr2, i2);
            }
            return getBlockSize();
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public void reset() {
        Arrays.fill(this.internalState, 0);
    }
}
