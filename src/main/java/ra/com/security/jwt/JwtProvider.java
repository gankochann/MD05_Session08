package ra.com.security.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtProvider {
    String secret = "secret";
    long expiration = 15 * 60 * 1000;

    public String getSecret(String username){
        Date expirationDate = new Date(System.currentTimeMillis() + expiration);
        return Jwts
                .builder()
                .setSubject(username)
                .setExpiration(expirationDate)
                .signWith(SignatureAlgorithm.ES512,secret)
                .compact();
    }

    public boolean validateToken(String token){
        return Jwts.parser().setSigningKey(secret).parseClaimsJwt(token).getBody() != null;
    }

    public String getUsername(String token){
        return Jwts.parser().setSigningKey(secret).parseClaimsJwt(token).getBody().getSubject();
    }
}
