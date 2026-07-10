
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
String responseMessage=(String)request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Batman Response Page</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:
    radial-gradient(circle at top,#222 0%,#111 30%,#000 100%);
    overflow:hidden;
}

/* Moon */

.moon{
    position:absolute;
    top:50px;
    right:100px;
    width:180px;
    height:180px;
    border-radius:50%;
    background:#f5f3ce;
    box-shadow:
    0 0 40px #fff,
    0 0 80px #fff;
}

/* Bat Signal */

.signal{
    position:absolute;
    top:80px;
    left:-150px;
    width:500px;
    height:120px;
    background:linear-gradient(
    90deg,
    transparent,
    rgba(255,255,180,.15),
    rgba(255,255,180,.6),
    rgba(255,255,180,.15),
    transparent);
    transform:rotate(-20deg);
    animation:signalMove 10s linear infinite;
}

@keyframes signalMove{
    0%{
        left:-300px;
    }
    100%{
        left:120%;
    }
}

/* Flying Bats */

.bat{
    position:absolute;
    color:#222;
    font-size:40px;
    animation:fly 12s linear infinite;
}

.bat1{
    top:100px;
    left:-100px;
}

.bat2{
    top:200px;
    left:-200px;
    animation-delay:3s;
}

.bat3{
    top:150px;
    left:-300px;
    animation-delay:6s;
}

@keyframes fly{
    from{
        transform:translateX(0);
    }
    to{
        transform:translateX(1800px);
    }
}

/* Main Card */

.container{
    width:550px;
    padding:40px;

    background:rgba(20,20,20,.8);

    border:2px solid #ffd700;

    border-radius:25px;

    text-align:center;

    box-shadow:
    0 0 20px #ffd700,
    0 0 50px rgba(255,215,0,.3);

    animation:popup 1s ease;

    z-index:10;
}

/* Batman Logo */

.logo{
    font-size:90px;
    color:#ffd700;
    margin-bottom:15px;

    animation:glowLogo 2s infinite alternate;
}

@keyframes glowLogo{
    from{
        text-shadow:0 0 10px #ffd700;
    }
    to{
        text-shadow:
        0 0 20px #ffd700,
        0 0 40px #ffd700;
    }
}

/* Message */

.message{
    color:white;
    font-size:30px;
    font-weight:bold;

    margin-bottom:30px;

    animation:textGlow 2s infinite alternate;
}

@keyframes textGlow{
    from{
        text-shadow:0 0 5px white;
    }
    to{
        text-shadow:
        0 0 15px white,
        0 0 25px #ffd700;
    }
}

/* Button */

.home-btn{
    display:inline-block;

    text-decoration:none;

    padding:15px 35px;

    background:#ffd700;

    color:black;

    font-weight:bold;

    border-radius:50px;

    transition:.4s;

    animation:pulse 2s infinite;
}

.home-btn:hover{
    transform:scale(1.08);
    box-shadow:
    0 0 20px #ffd700,
    0 0 50px #ffd700;
}

@keyframes pulse{
    0%{
        transform:scale(1);
    }
    50%{
        transform:scale(1.05);
    }
    100%{
        transform:scale(1);
    }
}

@keyframes popup{
    from{
        opacity:0;
        transform:scale(.5);
    }
    to{
        opacity:1;
        transform:scale(1);
    }
}

</style>

</head>

<body>

<div class="moon"></div>

<div class="signal"></div>

<div class="bat bat1">🦇</div>
<div class="bat bat2">🦇</div>
<div class="bat bat3">🦇</div>

<div class="container">

    <div class="logo">🦇</div>

    <div class="message">
        <%= responseMessage %>
    </div>

    <a href="studenthomepage.html" class="home-btn">
        🏠 RETURN TO BATCAVE
    </a>

</div>

</body>
</html>

