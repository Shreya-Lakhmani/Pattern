import java.util.*;

//Right Half Pyramid
class java{
public static void main(String[] args){
int N=5;
for(int i = 1; i <= N; i++){
for(int j = 1; j <= i; j++){
System.out.print('*');
}
System.out.println();
}
}
}

/*
*
**
***
****
*****
*/

//Inverted Right Half Pyramid
class java1{
public static void main(String[] args){
int n = 6;
for(int i = 1; i <= n; i++){
for(int j = 1; j <= n-i+1; j++){
System.out.print('*');
} 
System.out.println();
}
}
}

/*
******
*****
****
***
**
*
*/

//Inverted Left Half Pyramid
class java2{
public static void main(String[] args){
int n = 5;
for(int i =1; i<=n; i++){
for(int j= 1; j<=i-1;j++){
System.out.print(" ");
}
for(int j =1;j<=n-i+1;j++){
System.out.print("*");
}
System.out.println();
}
}
}

/*
*****
 ****
  ***
   **
    *
*/

// Left Half Pyramid
class java3{
public static void main(String[] args){
int n=5;
for(int i =1;i<=n;i++){
for(int j = 1;j<=n-i;j++){
System.out.print(" ");
}
for(int j = 1;j <= i;j++){
System.out.print("*");
}
System.out.println();
}
}
}

/*
    *
   **
  ***
 ****
*****
*/

// Full Pyramid
class java4{
public static void main(String[] args){
int n=5;
for(int i = 1; i <= n;i++){
for(int j = 1; j<=n-i; j++){
System.out.print(" ");
}
for(int j = 1; j<=2*i -1; j++){
System.out.print("*");
}
System.out.println();
}
}
}

/*
    *
   ***
  *****
 *******
*********
*/

// Inverted Full Pyramid
class java5{
public static void main(String[] args){
int N = 5;
for(int i = 1; i <= N; i++){
for(int j = 1; j <= i-1; j++){
System.out.print(" ");
}
for(int j = 1; j <= 2 * (N-i) + 1; j++){
System.out.print("*");
}
System.out.println();
}
}
}

/*
*********
 *******
  *****
   ***
    *
*/

// Half Diamond Star
class java6{
public static void main(String[] args){
int N = 5;
for(int i = 1;i<=N;i++){
for(int j = 1; j<=i; j++){
System.out.print("*");
}
System.out.println();
}
for(int i = 1;i<=N-1;i++){
for(int j = 1; j<=N-i; j++){
System.out.print("*");
}
System.out.println();
}
}
}

/*
*
**
***
****
*****
****
***
**
*
*/


class java7{
public static void main(String[] args){
int n=5;
int ch=65;
for(int i = 1; i <= n;i++){
for(int j = 1; j<=n-i+1; j++){
System.out.print((char)(ch - 1 + j) + "  ");
}
System.out.println();
}
}
}

/*
A  B  C  D  E
A  B  C  D
A  B  C
A  B
A
*/

class java8{
public static void main(String[] args){
int n = 5;
int ch = 65;
for(int i = 1; i <= n;i++){
for(int j = 1; j<=i; j++){
System.out.print((char)(ch - 1 + j) + "  ");
}
System.out.println();
}
}
}

/*
A
A  B
A  B  C
A  B  C  D
A  B  C  D  E
*/

class java9{
public static void main(String[] args){
int n=5;
int ch=65;
for(int i = 1; i <= n;i++){
for(int j = 1; j<=n-i+1; j++){
System.out.print((char)(ch + n - i) + "  ");
}
System.out.println();
}
}
}

/*
E  E  E  E  E
D  D  D  D
C  C  C
B  B
A
*/


class java10{
public static void main(String[] args){
int n = 5;
int ch = 65;
for(int i = 1; i <= n;i++){
for(int j = 1; j<=i; j++){
System.out.print((char)(ch + n - j) + "  ");
}
System.out.println();
}
}
}

/*
E
E  D
E  D  C
E  D  C  B
E  D  C  B  A
*/

class java11{
public static void main(String[] args){
int n = 5;
int ch = 69;
for(int i = 1; i <= n;i++){
for(int j = 1; j<=i; j++){
System.out.print((char)(ch - i + j) + "  ");
}
System.out.println();
}
}
}

/*
E
D  E
C  D  E
B  C  D  E
A  B  C  D  E
*/


class java12{
public static void main(String[] args){
int n=5;
int ch=65;
for(int i = 1; i <= n;i++){
for(int j = 1; j<=n-i+1; j++){
System.out.print((char)(ch + i - 1) + "  ");
}
System.out.println();
}
}
}

/*
A  A  A  A  A
B  B  B  B
C  C  C
D  D
E
*/

class java13{
public static void main(String[] args){
int n = 5;
int ch = 65;
for(int i = 1; i <= n;i++){
for(int j = i; j>=1; j--){
System.out.print((char)(ch + j - 1) + "  ");
}
System.out.println();
}
}
}

/*
A
B  A
C  B  A
D  C  B  A
E  D  C  B  A
*/

// Hourglass Pattern

class java14{
public static void main(String[] args){
int n = 4;
for(int i = 1; i <= n; i++){
for(int j =1; j <= i; j++){
System.out.print(" ");
}
for(int j = 1; j <= 2 * (n-i) +1; j++){
System.out.print("*");
}
System.out.println();
}
for(int i = 1; i <=n-1 ; i++){
for(int j =1; j <= n -i; j++){
System.out.print(" ");
}
for(int j =1; j <= 2* i + 1; j++){
System.out.print("*");
}
System.out.println();
}
}
}
/*
 *******
  *****
   ***
    *
   ***
  *****
 *******
*/


// Pascal triangle
class java15{
public static void main(String[] args){
int n = 6;
for(int i = 0; i < n; i++){
for(int j = 1; j<= n -i; j++){
System.out.print(" ");
}
int num = 1;
for(int j = 0; j <= i; j++){
System.out.print(num + " ");
num = num * (i-j)/(j+1);
}
System.out.println();
}
}
}

/*
      1
     1 1
    1 2 1
   1 3 3 1
  1 4 6 4 1
 1 5 10 10 5 1
*/


class java16{
public static void main(String[] args){
int n = 3;
for(int i = 1; i<= n-1; i++){
for(int j = 1; j <= i; j++){
System.out.print("*");
}
System.out.println();
}

for (int j = 0; j < n - 1; j++) {
System.out.print("*");
}
for (int j = 0; j < n + 1; j++) {
System.out.print(" ");
}
System.out.println("*");
for (int j = 0; j < 2 * n + 2; j++) {
System.out.print("*");
}
System.out.println();
for (int j = 0; j < n - 1; j++) {
System.out.print("*");
}
for (int j = 0; j < n + 1; j++) {
System.out.print(" ");
}
System.out.println("*");

for(int i = 1; i <= n-1; i++){
for(int j = 1; j <= n-i ; j++){
System.out.print("*");
}
System.out.println();
}
}
}
/*
*
**
**    *
********
**    *
**
*
*/

class java17{
public static void main(String[] args){
int n = 5;
for(int i = 1; i<= n-1; i++){
for(int j = 1; j <= i; j++){
if(j != n-1){
System.out.print("*");
}
else{
System.out.print("*");
for(j = 0 ;j <= n+1; j++){
System.out.print(" ");
}
System.out.print("*");
}
}
System.out.println();
}
for (int j = 0; j < 2 * n + 2; j++) {
System.out.print("*");
}
System.out.println();
for(int i = 1; i <= n-1; i++){
for(int j = 1; j <= n-i ; j++){
if(j != n-1){
System.out.print("*");
}
else{
System.out.print("*");
for(j = 0 ;j <= n+1; j++){
System.out.print(" ");
}
System.out.print("*");
}
}
System.out.println();
}
}
}
/*
*
**
***
****       *
************
****       *
***
**
*
*/


//Solid Square
class java18{
public static void main(String[] args){
int n = 4;
for(int i=1; i<=n; i++){
for(int j=1; j<=n;j++){
System.out.print("*");
}
System.out.println();
}
}
}

/*
****
****
****
****
*/

// Hollow Square

class java19{
public static void main(String[] args){
int n = 4;
for(int i = 1; i<=n; i++){
if(i == 1 || i == n){
for(int j = 1; j <= n; j++){
System.out.print("*");
}
}
else{
for(int j = 1; j <= n; j++){
if(j==1 || j == n){
System.out.print("*");
}
else{
System.out.print(" ");
}
}
}
System.out.println();
}
}
}
/*
****
*  *
*  *
****
*/

//Hollow Rectangle
class java20{
public static void main(String[] args){
int r = 6; 
int c = 15;
for(int i = 1; i <= r; i++){
for(int j = 1; j <= c; j++){
if(i == 1 || i == r || j == 1 || j == c){
System.out.print("*");
}
else{
System.out.print(" ");
}
}
System.out.println();
}
}
}
/*
***************
*             *
*             *
*             *
*             *
***************
*/

class java21{
public static void main(String[] args){
int n = 4;
for(int i = 1 ;i <= n; i++){
for(int j =1; j<= n-i; j++){
System.out.print(" ");
}
for(int j = 1; j <= 2 * i - 1; j++){
if(j == 1 || j == 2 * i - 1 || i == n){
System.out.print("*");
}
else{
System.out.print(" ");
}
}
System.out.println();
}
}
}

/*
   *   
  * *  
 *   * 
*******
*/




class butterfly{
public static void main(String[] args) {
int n=3;
for (int i = 1; i <= n; i++) {
for (int j = 1; j <= i; j++) {
System.out.print("*");
}
for (int j = 1; j <= 2 * (n - i); j++) {
System.out.print(" ");
}
for (int j = 1; j <= i; j++) {
System.out.print("*");
}
System.out.println();
}
for (int i = n; i >= 1; i--) {
for (int j = 1; j <= i; j++) {
System.out.print("*");
for (int j = 1; j <= 2 * (n - i); j++) {
System.out.print(" ");
}
for (int j = 1; j <= i; j++) {
System.out.print("*");
}
System.out.println();
}
}
}
/*
*        *
**      **
***    ***
****  ****
**********
**********
****  ****
***    ***
**      **
*        *
*/


class FloydTriangle{
public static void main(String[] args) {
int n = 5;
int num = 1;
for (int i = 1; i <= n; i++) {
for (int j = 1; j <= i; j++) {
num++;
}
System.out.println();
}
}
}
/*
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
*/


class FibonacciPattern{
public static void main(String[] args){
int n =5;
int a = 0, b = 1; // first two Fibonacci numbers
for (int i = 1; i <= n; i++){
for (int j = 1; j <= i; j++){
System.out.print(a + " "); // print current Fibonacci number
// Move to next Fibonacci number
int c = a + b;
a = b;
b = c;
}
System.out.println();
}
}
}


/*
0
1 1
2 3 5
8 13 21 34
55 89 144 233 377
*/

class PrimePattern{
static boolean isPrime(int num){
if (num < 2)
return false;
for (int i = 2; i <= Math.sqrt(num); i++){
if (num % i == 0)
return false;
}
return true;
}
public static void main(String[] args) {
int n = 5; 
int num = 2; // start from first prime
for (int i = 1; i <= n; i++) {
for (int j = 1; j <= i; j++) {
while (!isPrime(num)) {
num++;
}
System.out.print(num + " ");
num++;
}
System.out.println();
}
}
}
/*
2
3 5
7 11 13
17 19 23 29
31 37 41 43 47
*/

class java24{
public static void main(String[] args){
int n = 5;
for(int i = 0; i < n; i++){
for(int j = 0; j < n/2; j++){
System.out.print(" ");
}
for(int j = 0; j < n+2; j++){
if( i == 0 || i == n-1 || j == 0 || j == n+1){
System.out.print("*");
}
else{
System.out.print(" ");
}
}
System.out.println();
}
for(int i = 0; i < n; i++){
for(int j = 0; j < n/2; j++){
System.out.print(" ");
}
for(int j = 0; j < n+2; j++){
if(j == 0 || j == n+1){
System.out.print("@");
}
else{
System.out.print(" ");
}
}
System.out.println();
}
for(int i = 0; i< (n/2) + 1; i++){
for(int j = 0; j< 2 * n + 1; j++){
if(j >= i && j <= n-1-i || j >= n+1+i && j <= (n*2)-i){
System.out.print("*");
}
else{
System.out.print(" ");
}
}
System.out.println();
}
}
}
/*
  *******
  *     *
  *     *
  *     *
  *******
  @     @
  @     @
  @     @
  @     @
  @     @
***** *****
 ***   ***
  *     *
*/


















