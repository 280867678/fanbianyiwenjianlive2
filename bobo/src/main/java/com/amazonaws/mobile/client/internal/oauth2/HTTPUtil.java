package com.amazonaws.mobile.client.internal.oauth2;

import com.amazonaws.mobile.client.AWSMobileClient;
import com.amazonaws.mobile.client.internal.oauth2.OAuth2Constants;
import com.amazonaws.mobileconnectors.cognitoauth.exceptions.AuthClientException;
import com.amazonaws.mobileconnectors.cognitoauth.exceptions.AuthServiceException;
import com.amazonaws.util.StringUtils;
import com.microsoft.appcenter.http.DefaultHttpClient;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.signature.SignatureVisitor;

/* access modifiers changed from: package-private */
/* compiled from: OAuth2Client */
public class HTTPUtil {
    HTTPUtil() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0122  */
    public static String httpPost(URL url, Map<String, String> map, Map<String, String> map2) throws Exception {
        BufferedReader bufferedReader;
        Throwable th;
        Exception e;
        InputStream inputStream;
        if (url == null || map2 == null || map2.size() < 1) {
            throw new AuthClientException("Invalid http request parameters");
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        DataOutputStream dataOutputStream = null;
        try {
            httpsURLConnection.setRequestMethod(DefaultHttpClient.METHOD_POST);
            httpsURLConnection.setDoOutput(true);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpsURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpsURLConnection.addRequestProperty("x-amz-user-agent", AWSMobileClient.USER_AGENT);
            httpsURLConnection.setRequestProperty("User-Agent", httpsURLConnection.getRequestProperty("User-Agent") + ConstantUtils.PLACEHOLDER_STR_ONE + AWSMobileClient.USER_AGENT);
            StringBuilder sb = new StringBuilder();
            int size = map2.size();
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                sb.append(URLEncoder.encode(entry2.getKey(), "UTF-8"));
                sb.append(SignatureVisitor.INSTANCEOF);
                sb.append(URLEncoder.encode(entry2.getValue(), "UTF-8"));
                int i = size - 1;
                if (size > 1) {
                    sb.append(Typography.amp);
                }
                size = i;
            }
            String sb2 = sb.toString();
            DataOutputStream dataOutputStream2 = new DataOutputStream(httpsURLConnection.getOutputStream());
            try {
                dataOutputStream2.writeBytes(sb2);
                dataOutputStream2.flush();
                httpsURLConnection.getHeaderFields();
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 500) {
                    throw new AuthServiceException(httpsURLConnection.getResponseMessage());
                }
                if (responseCode < 400) {
                    inputStream = httpsURLConnection.getInputStream();
                } else {
                    inputStream = httpsURLConnection.getErrorStream();
                }
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                try {
                    StringBuilder sb3 = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb3.append(readLine);
                        } else {
                            String sb4 = sb3.toString();
                            dataOutputStream2.close();
                            bufferedReader.close();
                            return sb4;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    dataOutputStream = dataOutputStream2;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = dataOutputStream2;
                    if (dataOutputStream != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader = null;
                dataOutputStream = dataOutputStream2;
                throw e;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                dataOutputStream = dataOutputStream2;
                if (dataOutputStream != null) {
                }
                if (bufferedReader != null) {
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader = null;
            throw e;
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            throw th;
        }
    }

    public static OAuth2Tokens parseHttpResponse(String str) throws JSONException {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Invalid (null) response from Amazon Cognito Auth endpoint");
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString(OAuth2Constants.TokenResponseFields.ERROR.toString(), null);
        String optString2 = jSONObject.optString(OAuth2Constants.TokenResponseFields.ERROR_DESCRIPTION.toString(), null);
        String optString3 = jSONObject.optString(OAuth2Constants.TokenResponseFields.ERROR_URI.toString(), null);
        if (optString == null) {
            String optString4 = jSONObject.optString(OAuth2Constants.TokenResponseFields.EXPIRES_IN.toString());
            return new OAuth2Tokens(jSONObject.getString(OAuth2Constants.TokenResponseFields.ACCESS_TOKEN.toString()), jSONObject.optString(OAuth2Constants.TokenResponseFields.ID_TOKEN.toString(), null), jSONObject.optString(OAuth2Constants.TokenResponseFields.REFRESH_TOKEN.toString(), null), jSONObject.getString(OAuth2Constants.TokenResponseFields.TOKEN_TYPE.toString()), !StringUtils.isBlank(optString4) ? Long.valueOf(Long.parseLong(optString4)) : null, Long.valueOf(System.currentTimeMillis() / 1000), jSONObject.optString(OAuth2Constants.SCOPES, null));
        }
        throw new OAuth2Exception("Failed to exchange code for tokens", optString, optString2, optString3);
    }
}
