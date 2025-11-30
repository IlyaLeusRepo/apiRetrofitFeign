package api.learn.utils;

import javax.net.ssl.*;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;

public class SocketHelper {
    private static final String CONTEXT = "TLSv1.2";
    private static final TrustAllCertsManager TRUST_ALL_CERTS_MANAGER = new TrustAllCertsManager();

    /**
     * @return {@link SSLSocketFactory} with trust in any SSL certificates context
     */
    public static SSLSocketFactory getTrustAllCrtSocketFactory() {
        return getTrustAllCrtSocketFactory(CONTEXT, TRUST_ALL_CERTS_MANAGER);
    }

    /**
     * @param context - Transport Security Protocol
     * @param manager - TrustManager for X509 certificates
     * @return {@link SSLSocketFactory} with trust in any SSL certificates context
     */
    private static SSLSocketFactory getTrustAllCrtSocketFactory(String context, X509TrustManager manager) {
        try {
            final SSLContext sslContext = SSLContext.getInstance(context);
            sslContext.init(null, new X509TrustManager[]{manager}, new SecureRandom());
            return sslContext.getSocketFactory();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * @return {@link X509TrustManager} with trust in any X509 certificates
     */
    public static X509TrustManager getTrustAllCrtManager() {
        return TRUST_ALL_CERTS_MANAGER;
    }

    public static class TrustAllCertsManager implements X509TrustManager {

        @Override
        @SuppressWarnings({"java:S4830"})
        public void checkClientTrusted(X509Certificate[] chain, String authType) {
            // do nothing
        }

        @Override
        @SuppressWarnings({"java:S4830"})
        public void checkServerTrusted(X509Certificate[] chain, String authType) {
            // do nothing
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }
}
